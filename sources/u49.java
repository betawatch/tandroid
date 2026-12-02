// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
