// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qh9 implements SensorEventListener {
    public final /* synthetic */ vh9 a;

    public qh9(vh9 vh9Var) {
        this.a = vh9Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        vh9 vh9Var = this.a;
        vh9Var.L6 = f;
        float f2 = fArr[1];
        vh9Var.M6 = f2;
        float f3 = fArr[2];
        if (vh9Var.P6) {
            return;
        }
        vh9Var.N6 = f;
        vh9Var.O6 = f2;
        vh9Var.P6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
