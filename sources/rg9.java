// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rg9 implements SensorEventListener {
    public final /* synthetic */ wg9 a;

    public rg9(wg9 wg9Var) {
        this.a = wg9Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        wg9 wg9Var = this.a;
        wg9Var.L6 = f;
        float f2 = fArr[1];
        wg9Var.M6 = f2;
        float f3 = fArr[2];
        if (wg9Var.P6) {
            return;
        }
        wg9Var.N6 = f;
        wg9Var.O6 = f2;
        wg9Var.P6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
