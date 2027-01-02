// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q19 implements SensorEventListener {
    public final /* synthetic */ v19 a;

    public q19(v19 v19Var) {
        this.a = v19Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        v19 v19Var = this.a;
        v19Var.Q6 = f;
        float f2 = fArr[1];
        v19Var.R6 = f2;
        float f3 = fArr[2];
        if (v19Var.U6) {
            return;
        }
        v19Var.S6 = f;
        v19Var.T6 = f2;
        v19Var.U6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
