package tw.edu.pu.csim.tcyang.basicui

import android.app.Activity
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import tw.edu.pu.csim.tcyang.basicui.ui.theme.BasicUITheme
import androidx.compose.runtime.DisposableEffect

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasicUITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Main(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // 使用 remember 儲存 MediaPlayer 實例
    var mper by remember { mutableStateOf<MediaPlayer?>(null) }

    // 狀態：用於切換青蛙和企鵝的圖片資源 ID
    var frogOrPenguinId by remember { mutableStateOf(R.drawable.animal2) } // 預設為青蛙 (animal2)

    // 使用 DisposableEffect 在 Main 函數結束時釋放 MediaPlayer，確保資源清理
    DisposableEffect(Unit) {
        onDispose {
            mper?.release()
            mper = null
        }
    }

    // 定義一個通用函式來處理音樂播放/切換邏輯
    fun startNewAudio(resourceId: Int) {
        // 1. 釋放現有的資源 (如果存在)
        mper?.release()
        mper = null

        // 2. 創建並開始新的播放
        try {
            mper = MediaPlayer.create(context, resourceId)
            mper?.start()
        } catch (e: Exception) {
            println("Error starting MediaPlayer: ${e.message}")
        }
    }


    val Animals = listOf(R.drawable.animal0, R.drawable.animal1,
        R.drawable.animal2, R.drawable.animal3,
        R.drawable.animal4, R.drawable.animal5,
        R.drawable.animal6, R.drawable.animal7,
        R.drawable.animal8, R.drawable.animal9)

    val AnimalsName = arrayListOf("鴨子","企鵝",
        "青蛙","貓頭鷹","海豚", "牛", "無尾熊", "獅子", "狐狸", "小雞")


    Column (
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFE0BBE4)), // 淺紫色背景
        horizontalAlignment = Alignment.CenterHorizontally, // 水平置中
        verticalArrangement = Arrangement.Top // 垂直靠上
    ) {
        // 標題 Text
        Text(
            text = stringResource(R.string.app_title),
            fontSize = 25.sp,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.size(10.dp))

        // 作者 Text
        Text(
            text = stringResource(R.string.app_author),
            fontSize = 20.sp,
            color = Color(0xFF654321) // 咖啡色
        )

        Spacer(modifier = Modifier.size(10.dp))

        Row {
            // Android 圖示 (圓形、黃色背景、透明度 0.6f)
            Image(
                painter = painterResource(id = R.drawable.android),
                contentDescription = "Android 圖示",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Yellow),
                alpha = 0.6f,
            )

            // Compose 圖示
            Image(
                painter = painterResource(id = R.drawable.compose),
                contentDescription = "Compose icon",
                modifier = Modifier.size(100.dp)
            )

            // Firebase 圖示
            Image(
                painter = painterResource(id = R.drawable.firebase),
                contentDescription = "Firebase icon",
                modifier = Modifier.size(100.dp)
            )

        }

        Spacer(modifier = Modifier.size(10.dp))

        // LazyRow (動物水平滾動列表)
        LazyRow {
            items(51) { index ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "$index:")
                    Text(text = AnimalsName[index % 10])

                    Image(
                        painter = painterResource(id = Animals[index % 10]),
                        contentDescription = "可愛動物",
                        modifier = Modifier.size(60.dp)
                    )
                }
                Spacer(modifier = Modifier.size(8.dp))
            }
        }

        // 按鈕區塊
        Spacer(modifier = Modifier.size(10.dp))

        // *** 第一個 Row：包含三個主要功能按鈕 (等寬) ***
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // 歡迎修課按鈕 (綠色，播放 R.raw.tcyang)
            Button(
                onClick = {
                    startNewAudio(R.raw.tcyang)
                },
                modifier = Modifier
                    .weight(1f) // 等寬佈局
                    .padding(horizontal = 4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "歡迎", color = Color.Blue, fontSize = 16.sp)
                    Text(text = "修課", color = Color.Red, fontSize = 16.sp)
                    Image(
                        painter = painterResource(id = R.drawable.teacher),
                        contentDescription = "teacher icon",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // 展翅飛翔按鈕 (藍色，播放 R.raw.fly)
            Button(
                onClick = {
                    startNewAudio(R.raw.fly)
                },
                modifier = Modifier
                    .weight(1f) // 等寬佈局
                    .padding(horizontal = 4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "展翅飛翔", color = Color.White, fontSize = 16.sp)
                    Image(
                        painter = painterResource(id = R.drawable.fly),
                        contentDescription = "fly icon",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // 結束 App 按鈕
            Button(onClick = {
                // 按鈕點擊時手動釋放資源
                mper?.release()
                mper = null
                // 結束 Activity
                (context as Activity).finish()
            },
                modifier = Modifier
                    .weight(1f) // 等寬佈局
                    .padding(horizontal = 4.dp),
            ) {
                Text(text = "結束App")
            }
        }

        Spacer(modifier = Modifier.size(10.dp))

        // *** 第二個 Row：包含青蛙/企鵝切換按鈕 (圖形切換按鈕) ***
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center // 置中
        ) {
            // 圖形按鈕：青蛙/企鵝切換
            Button(
                onClick = {
                    // 切換圖片：如果是青蛙(animal2)，就切換成企鵝(animal1)，反之亦然。
                    frogOrPenguinId = if (frogOrPenguinId == R.drawable.animal2) {
                        R.drawable.animal1 // 企鵝
                    } else {
                        R.drawable.animal2 // 青蛙
                    }
                },
                modifier = Modifier
                    .fillMaxWidth(0.9f) // 佔用大部分寬度
                    .padding(horizontal = 4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // 顯示當前的動物名稱
                    Text(
                        text = if (frogOrPenguinId == R.drawable.animal2) "切換動物：青蛙" else "切換動物：企鵝",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                    // 顯示當前的動物圖片 (實現兩張圖片中切換)
                    Image(
                        painter = painterResource(id = frogOrPenguinId),
                        contentDescription = "Frog or Penguin toggle icon",
                        modifier = Modifier.size(40.dp) // 放大圖片
                    )
                }
            }
        }

        Spacer(modifier = Modifier.size(10.dp))
    }
}

