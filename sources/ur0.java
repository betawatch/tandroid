// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ur0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final /* synthetic */ wr0 d;

    public ur0(wr0 wr0Var) {
        this.d = wr0Var;
    }

    public final void a() {
        if (this.b == null || this.c == null) {
            return;
        }
        wr0 wr0Var = this.d;
        if (wr0Var.k != null) {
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
                    wr0Var.k.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        wr0 wr0Var = this.d;
        oz ozVar = wr0Var.q;
        if (ozVar != null) {
            gl.r(ozVar);
            wr0Var.q = null;
        }
        if (wr0Var.l || wr0Var.k == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.a;
        if (sensorEvent.sensor.getType() == 1) {
            this.b = sensorEvent.values;
        }
        if (sensorEvent.sensor.getType() == 2) {
            this.c = sensorEvent.values;
        }
        long j = wr0Var.h;
        if (currentTimeMillis >= j) {
            a();
            return;
        }
        oz ozVar2 = new oz(this, (byte) 27);
        wr0Var.q = ozVar2;
        gl.e3(ozVar2, j - currentTimeMillis);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
