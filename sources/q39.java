// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q39 implements SensorEventListener {
    public final /* synthetic */ v39 a;

    public q39(v39 v39Var) {
        this.a = v39Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        v39 v39Var = this.a;
        v39Var.I6 = f;
        float f2 = fArr[1];
        v39Var.J6 = f2;
        float f3 = fArr[2];
        if (v39Var.M6) {
            return;
        }
        v39Var.K6 = f;
        v39Var.L6 = f2;
        v39Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
