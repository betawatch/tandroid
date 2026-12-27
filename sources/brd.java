// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class brd implements SensorEventListener {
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
            ord.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            ord.h = ceil;
        }
        if (ceil > ord.q) {
            if (ord.k) {
                ord.k = false;
                an.r(ord.m);
            }
            if (ord.j) {
                return;
            }
            ord.j = true;
            an.i3(ord.l, Math.abs(ord.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            vh7 vh7Var = x.y0;
            if (vh7Var != null && (vh7.d5(vh7Var.k) || x.y0.s4())) {
                return;
            }
        }
        if (ord.j) {
            ord.j = false;
            an.r(ord.l);
        }
        if (ord.k) {
            return;
        }
        ord.k = true;
        an.i3(ord.m, Math.abs(ord.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
