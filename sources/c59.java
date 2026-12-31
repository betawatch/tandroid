// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c59 implements SensorEventListener {
    public final /* synthetic */ h59 a;

    public c59(h59 h59Var) {
        this.a = h59Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        h59 h59Var = this.a;
        h59Var.Q6 = f;
        float f2 = fArr[1];
        h59Var.R6 = f2;
        float f3 = fArr[2];
        if (h59Var.U6) {
            return;
        }
        h59Var.S6 = f;
        h59Var.T6 = f2;
        h59Var.U6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
