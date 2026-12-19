package com.example.class10solutions

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF0D6EFD),
                    background = Color(0xFF1E1E1E),
                    surface = Color(0xFF2A2A2A)
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}

data class Subject(val name: String, val chapters: List<String>)

@Composable
fun AppNavigation() {
    var selectedSubject by remember { mutableStateOf<Subject?>(null) }
    val context = LocalContext.current

    val subjects = listOf(
        Subject("सामाजिक विज्ञान (SST)", listOf("संसाधन एवं विकास", "वन एवं वन्य जीव", "जल संसाधन")),
        Subject("विज्ञान (Science)", listOf("रासायनिक अभिक्रियाएँ", "अम्ल, क्षारक एवं लवण", "धातु एवं अधातु")),
        Subject("गणित (Maths)", listOf("वास्तविक संख्याएँ", "बहुपद", "दो चर वाले रैखिक समीकरण")),
        Subject("हिंदी (Hindi)", listOf("पद", "राम-लक्ष्मण परशुराम संवाद", "नेताजी का चश्मा"))
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            "Class 10 Solutions Hindi Medium",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (selectedSubject == null) {
            Text("विषय चुनें (Select Subject):", color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn {
                items(subjects) { subject ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Button(
                            onClick = { selectedSubject = subject },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(subject.name)
                        }
                    }
                }
            }
        } else {
            Button(onClick = { selectedSubject = null }) {
                Text("← पीछे जाएँ")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Chapters - ${selectedSubject?.name}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            selectedSubject?.chapters?.forEach { chapter ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            chapter,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {
                                Toast.makeText(
                                    context,
                                    "ऐड देखकर नोट्स डाउनलोड करें...",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }) {
                                Text("नोट्स PDF")
                            }
                            Button(onClick = {
                                Toast.makeText(
                                    context,
                                    "ऐड देखकर Q&A डाउनलोड करें...",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }) {
                                Text("Q&A PDF")
                            }
                        }
                    }
                }
            }
        }
    }
}
