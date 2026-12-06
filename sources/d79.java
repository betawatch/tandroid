// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d79 implements SensorEventListener {
    public final /* synthetic */ i79 a;

    public d79(i79 i79Var) {
        this.a = i79Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        i79 i79Var = this.a;
        i79Var.I6 = f;
        float f2 = fArr[1];
        i79Var.J6 = f2;
        float f3 = fArr[2];
        if (i79Var.M6) {
            return;
        }
        i79Var.K6 = f;
        i79Var.L6 = f2;
        i79Var.M6 = true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
