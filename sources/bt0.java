// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bt0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ ft0 d;

    public bt0(ft0 ft0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = ft0Var;
                this.c = new float[3];
                break;
            default:
                this.d = ft0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        ft0 ft0Var = this.d;
        switch (b) {
            case 0:
                if (ft0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        ft0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (ft0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        ft0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        ft0 ft0Var = this.d;
        switch (b) {
            case 0:
                tz tzVar = ft0Var.m;
                if (tzVar != null) {
                    am.r(tzVar);
                    ft0Var.m = null;
                }
                if (!ft0Var.l && ft0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = ft0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        tz tzVar2 = new tz(this, (byte) 28);
                        ft0Var.m = tzVar2;
                        am.g3(tzVar2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                tz tzVar3 = ft0Var.o;
                if (tzVar3 != null) {
                    am.r(tzVar3);
                    ft0Var.o = null;
                }
                if (!ft0Var.l && ft0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = ft0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        tz tzVar4 = new tz(this, (byte) 29);
                        ft0Var.o = tzVar4;
                        am.g3(tzVar4, j2 - currentTimeMillis2);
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
