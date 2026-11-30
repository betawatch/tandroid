// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tr0 implements SensorEventListener {
    public final /* synthetic */ byte a;
    public long b;
    public float[] c;
    public final /* synthetic */ wr0 d;

    public tr0(wr0 wr0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = wr0Var;
                this.c = new float[3];
                break;
            default:
                this.d = wr0Var;
                break;
        }
    }

    public final void c() {
        byte b = this.a;
        wr0 wr0Var = this.d;
        switch (b) {
            case 0:
                if (wr0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        wr0Var.k.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                float[] fArr = this.c;
                if (wr0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        wr0Var.k.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        wr0 wr0Var = this.d;
        switch (b) {
            case 0:
                oz ozVar = wr0Var.m;
                if (ozVar != null) {
                    gl.r(ozVar);
                    wr0Var.m = null;
                }
                if (!wr0Var.l && wr0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = wr0Var.c;
                    if (currentTimeMillis >= j) {
                        c();
                        break;
                    } else {
                        oz ozVar2 = new oz(this, (byte) 25);
                        wr0Var.m = ozVar2;
                        gl.e3(ozVar2, j - currentTimeMillis);
                        break;
                    }
                }
                break;
            default:
                oz ozVar3 = wr0Var.o;
                if (ozVar3 != null) {
                    gl.r(ozVar3);
                    wr0Var.o = null;
                }
                if (!wr0Var.l && wr0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = wr0Var.e;
                    if (currentTimeMillis2 >= j2) {
                        c();
                        break;
                    } else {
                        oz ozVar4 = new oz(this, (byte) 26);
                        wr0Var.o = ozVar4;
                        gl.e3(ozVar4, j2 - currentTimeMillis2);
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
