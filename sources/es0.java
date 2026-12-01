// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class es0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ is0 d;

    public es0(is0 is0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = is0Var;
                this.c = new float[3];
                break;
            default:
                this.d = is0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        is0 is0Var = this.d;
        switch (b) {
            case 0:
                if (is0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        is0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (is0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        is0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        is0 is0Var = this.d;
        switch (b) {
            case 0:
                rz rzVar = is0Var.m;
                if (rzVar != null) {
                    gl.r(rzVar);
                    is0Var.m = null;
                }
                if (!is0Var.l && is0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = is0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        rz rzVar2 = new rz(this, (byte) 27);
                        is0Var.m = rzVar2;
                        gl.e3(rzVar2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                rz rzVar3 = is0Var.o;
                if (rzVar3 != null) {
                    gl.r(rzVar3);
                    is0Var.o = null;
                }
                if (!is0Var.l && is0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = is0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        rz rzVar4 = new rz(this, (byte) 28);
                        is0Var.o = rzVar4;
                        gl.e3(rzVar4, j2 - currentTimeMillis2);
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
