// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a89 implements SensorEventListener {
    public final /* synthetic */ f89 a;

    public a89(f89 f89Var) {
        this.a = f89Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        f89 f89Var = this.a;
        f89Var.I6 = f;
        float f2 = fArr[1];
        f89Var.J6 = f2;
        float f3 = fArr[2];
        if (f89Var.M6) {
            return;
        }
        f89Var.K6 = f;
        f89Var.L6 = f2;
        f89Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
