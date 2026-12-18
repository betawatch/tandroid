// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cg9 implements SensorEventListener {
    public final /* synthetic */ hg9 a;

    public cg9(hg9 hg9Var) {
        this.a = hg9Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        hg9 hg9Var = this.a;
        hg9Var.L6 = f;
        float f2 = fArr[1];
        hg9Var.M6 = f2;
        float f3 = fArr[2];
        if (hg9Var.P6) {
            return;
        }
        hg9Var.N6 = f;
        hg9Var.O6 = f2;
        hg9Var.P6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
