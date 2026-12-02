// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class fs0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final /* synthetic */ is0 d;

    public fs0(is0 is0Var) {
        this.d = is0Var;
    }

    public final void a() {
        if (this.b == null || this.c == null) {
            return;
        }
        is0 is0Var = this.d;
        if (is0Var.k != null) {
            this.a = System.currentTimeMillis();
            float[] fArr = new float[9];
            if (SensorManager.getRotationMatrix(fArr, new float[9], this.b, this.c)) {
                SensorManager.getOrientation(fArr, new float[3]);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("absolute", true);
                    jSONObject.put("alpha", -r7[0]);
                    jSONObject.put("beta", -r7[1]);
                    jSONObject.put("gamma", r7[2]);
                    is0Var.k.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        is0 is0Var = this.d;
        rz rzVar = is0Var.q;
        if (rzVar != null) {
            gl.r(rzVar);
            is0Var.q = null;
        }
        if (is0Var.l || is0Var.k == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.a;
        if (sensorEvent.sensor.getType() == 1) {
            this.b = sensorEvent.values;
        }
        if (sensorEvent.sensor.getType() == 2) {
            this.c = sensorEvent.values;
        }
        long j = is0Var.h;
        if (currentTimeMillis >= j) {
            a();
            return;
        }
        rz rzVar2 = new rz(this, (byte) 29);
        is0Var.q = rzVar2;
        gl.e3(rzVar2, j - currentTimeMillis);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
