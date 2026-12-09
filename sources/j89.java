// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j89 implements SensorEventListener {
    public final /* synthetic */ o89 a;

    public j89(o89 o89Var) {
        this.a = o89Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        o89 o89Var = this.a;
        o89Var.I6 = f;
        float f2 = fArr[1];
        o89Var.J6 = f2;
        float f3 = fArr[2];
        if (o89Var.M6) {
            return;
        }
        o89Var.K6 = f;
        o89Var.L6 = f2;
        o89Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
