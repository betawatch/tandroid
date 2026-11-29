// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r29 implements SensorEventListener {
    public final /* synthetic */ w29 a;

    public r29(w29 w29Var) {
        this.a = w29Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        w29 w29Var = this.a;
        w29Var.I6 = f;
        float f2 = fArr[1];
        w29Var.J6 = f2;
        float f3 = fArr[2];
        if (w29Var.M6) {
            return;
        }
        w29Var.K6 = f;
        w29Var.L6 = f2;
        w29Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
