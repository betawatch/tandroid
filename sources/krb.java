// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class krb implements SensorEventListener {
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
            xrb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            xrb.h = ceil;
        }
        if (ceil > xrb.q) {
            if (xrb.k) {
                xrb.k = false;
                hl.r(xrb.m);
            }
            if (xrb.j) {
                return;
            }
            xrb.j = true;
            hl.e3(xrb.l, Math.abs(xrb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            a77 a77Var = z.v0;
            if (a77Var != null && (a77.Q4(a77Var.k) || z.v0.g4())) {
                return;
            }
        }
        if (xrb.j) {
            xrb.j = false;
            hl.r(xrb.l);
        }
        if (xrb.k) {
            return;
        }
        xrb.k = true;
        hl.e3(xrb.m, Math.abs(xrb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
