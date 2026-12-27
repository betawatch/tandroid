// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ku0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ ou0 d;

    public ku0(ou0 ou0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = ou0Var;
                this.c = new float[3];
                break;
            default:
                this.d = ou0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        ou0 ou0Var = this.d;
        switch (b) {
            case 0:
                if (ou0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        ou0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (ou0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        ou0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
                    } catch (Exception unused2) {
                    }
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[2] = 0.0f;
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        byte b = this.a;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        byte b = this.a;
        ou0 ou0Var = this.d;
        switch (b) {
            case 0:
                f00 f00Var = ou0Var.m;
                if (f00Var != null) {
                    an.r(f00Var);
                    ou0Var.m = null;
                }
                if (!ou0Var.l && ou0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = ou0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        f00 f00Var2 = new f00(this, (byte) 29);
                        ou0Var.m = f00Var2;
                        an.i3(f00Var2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                lu0 lu0Var = ou0Var.o;
                if (lu0Var != null) {
                    an.r(lu0Var);
                    ou0Var.o = null;
                }
                if (!ou0Var.l && ou0Var.k != null) {
                    float[] fArr = this.c;
                    byte b2 = 0;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = ou0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        lu0 lu0Var2 = new lu0(this, b2);
                        ou0Var.o = lu0Var2;
                        an.i3(lu0Var2, j2 - currentTimeMillis2);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(Sensor sensor, int i) {
    }

    private final void b(Sensor sensor, int i) {
    }
}
