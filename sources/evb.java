// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class evb implements SensorEventListener {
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
            svb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            svb.h = ceil;
        }
        if (ceil > svb.q) {
            if (svb.k) {
                svb.k = false;
                ul.r(svb.m);
            }
            if (svb.j) {
                return;
            }
            svb.j = true;
            ul.f3(svb.l, Math.abs(svb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            k97 k97Var = z.v0;
            if (k97Var != null && (k97.R4(k97Var.k) || z.v0.h4())) {
                return;
            }
        }
        if (svb.j) {
            svb.j = false;
            ul.r(svb.l);
        }
        if (svb.k) {
            return;
        }
        svb.k = true;
        ul.f3(svb.m, Math.abs(svb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
