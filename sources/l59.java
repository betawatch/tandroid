// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l59 implements SensorEventListener {
    public final /* synthetic */ q59 a;

    public l59(q59 q59Var) {
        this.a = q59Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        q59 q59Var = this.a;
        q59Var.I6 = f;
        float f2 = fArr[1];
        q59Var.J6 = f2;
        float f3 = fArr[2];
        if (q59Var.M6) {
            return;
        }
        q59Var.K6 = f;
        q59Var.L6 = f2;
        q59Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
