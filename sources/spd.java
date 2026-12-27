// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class spd implements SensorEventListener {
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
            fqd.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            fqd.h = ceil;
        }
        if (ceil > fqd.q) {
            if (fqd.k) {
                fqd.k = false;
                an.r(fqd.m);
            }
            if (fqd.j) {
                return;
            }
            fqd.j = true;
            an.i3(fqd.l, Math.abs(fqd.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            hh7 hh7Var = x.y0;
            if (hh7Var != null && (hh7.d5(hh7Var.k) || x.y0.s4())) {
                return;
            }
        }
        if (fqd.j) {
            fqd.j = false;
            an.r(fqd.l);
        }
        if (fqd.k) {
            return;
        }
        fqd.k = true;
        an.i3(fqd.m, Math.abs(fqd.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
