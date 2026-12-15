// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b99 implements SensorEventListener {
    public final /* synthetic */ g99 a;

    public b99(g99 g99Var) {
        this.a = g99Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        g99 g99Var = this.a;
        g99Var.I6 = f;
        float f2 = fArr[1];
        g99Var.J6 = f2;
        float f3 = fArr[2];
        if (g99Var.M6) {
            return;
        }
        g99Var.K6 = f;
        g99Var.L6 = f2;
        g99Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
