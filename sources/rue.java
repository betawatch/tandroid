// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rue implements SensorEventListener {
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float ceil;
        float f = sensorEvent.values[0];
        if (f <= 0.0f) {
            f = 0.1f;
        }
        if (a.x || !a.w) {
            return;
        }
        if (f > 500.0f) {
            ceil = 1.0f;
            eve.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            eve.h = ceil;
        }
        if (ceil > eve.q) {
            if (eve.k) {
                eve.k = false;
                pm.r(eve.m);
            }
            if (eve.j) {
                return;
            }
            eve.j = true;
            pm.i3(eve.l, Math.abs(eve.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            n57 n57Var = x.y0;
            if (n57Var != null && (n57.f5(n57Var.k) || x.y0.u4())) {
                return;
            }
        }
        if (eve.j) {
            eve.j = false;
            pm.r(eve.l);
        }
        if (eve.k) {
            return;
        }
        eve.k = true;
        pm.i3(eve.m, Math.abs(eve.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
