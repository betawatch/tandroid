// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h99 implements SensorEventListener {
    public final /* synthetic */ m99 a;

    public h99(m99 m99Var) {
        this.a = m99Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        m99 m99Var = this.a;
        m99Var.I6 = f;
        float f2 = fArr[1];
        m99Var.J6 = f2;
        float f3 = fArr[2];
        if (m99Var.M6) {
            return;
        }
        m99Var.K6 = f;
        m99Var.L6 = f2;
        m99Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
