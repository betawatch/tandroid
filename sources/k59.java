// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k59 implements SensorEventListener {
    public final /* synthetic */ p59 a;

    public k59(p59 p59Var) {
        this.a = p59Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        p59 p59Var = this.a;
        p59Var.I6 = f;
        float f2 = fArr[1];
        p59Var.J6 = f2;
        float f3 = fArr[2];
        if (p59Var.M6) {
            return;
        }
        p59Var.K6 = f;
        p59Var.L6 = f2;
        p59Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
