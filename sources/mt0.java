// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mt0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ qt0 d;

    public mt0(qt0 qt0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = qt0Var;
                this.c = new float[3];
                break;
            default:
                this.d = qt0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        qt0 qt0Var = this.d;
        switch (b) {
            case 0:
                if (qt0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        qt0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (qt0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        qt0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        qt0 qt0Var = this.d;
        switch (b) {
            case 0:
                qz qzVar = qt0Var.m;
                if (qzVar != null) {
                    nm.r(qzVar);
                    qt0Var.m = null;
                }
                if (!qt0Var.l && qt0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = qt0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        qz qzVar2 = new qz(this, (byte) 29);
                        qt0Var.m = qzVar2;
                        nm.i3(qzVar2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                nt0 nt0Var = qt0Var.o;
                if (nt0Var != null) {
                    nm.r(nt0Var);
                    qt0Var.o = null;
                }
                if (!qt0Var.l && qt0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = qt0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        nt0 nt0Var2 = new nt0(this, (byte) 0);
                        qt0Var.o = nt0Var2;
                        nm.i3(nt0Var2, j2 - currentTimeMillis2);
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
