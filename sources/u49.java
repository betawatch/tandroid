// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u49 implements SensorEventListener {
    public final /* synthetic */ z49 a;

    public u49(z49 z49Var) {
        this.a = z49Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        z49 z49Var = this.a;
        z49Var.I6 = f;
        float f2 = fArr[1];
        z49Var.J6 = f2;
        float f3 = fArr[2];
        if (z49Var.M6) {
            return;
        }
        z49Var.K6 = f;
        z49Var.L6 = f2;
        z49Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
