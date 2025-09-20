package sam.padgtt.practic1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sam.padgtt.practic1.ui.theme.Practic1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //Establece el tema, se trae colores, tipografia y otros visuales
            MaterialTheme {
                //Pantalla principal
                ContadorScreen()
            }
        }
    }
}

/*
Contador Screen
-Mostrar un titulo
-Un contador
- Un boton que incremente el valor mostrado en el contador
 */

@Composable
fun ContadorScreen(){
    //Estado del contador, al cambiar Compose "recompone" y actualiza la UI
    var cuenta by remember { mutableStateOf(value = 0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
    Text(
        text = "Contador",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "valor actual: $cuenta" ,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(height = 18.dp))

        Button(
            onClick = { cuenta = cuenta +1}
        ) {
            Text(text = "Incrementar")
        }
    }


}