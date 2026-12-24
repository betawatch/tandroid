// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b0c implements SensorEventListener {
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
            p0c.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            p0c.h = ceil;
        }
        if (ceil > p0c.q) {
            if (p0c.k) {
                p0c.k = false;
                bm.r(p0c.m);
            }
            if (p0c.j) {
                return;
            }
            p0c.j = true;
            bm.h3(p0c.l, Math.abs(p0c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.I()) {
                return;
            }
            fc7 fc7Var = y.v0;
            if (fc7Var != null && (fc7.b5(fc7Var.k) || y.v0.q4())) {
                return;
            }
        }
        if (p0c.j) {
            p0c.j = false;
            bm.r(p0c.l);
        }
        if (p0c.k) {
            return;
        }
        p0c.k = true;
        bm.h3(p0c.m, Math.abs(p0c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
