// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jtb implements SensorEventListener {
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
            wtb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            wtb.h = ceil;
        }
        if (ceil > wtb.q) {
            if (wtb.k) {
                wtb.k = false;
                pl.r(wtb.m);
            }
            if (wtb.j) {
                return;
            }
            wtb.j = true;
            pl.f3(wtb.l, Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            u87 u87Var = z.v0;
            if (u87Var != null && (u87.R4(u87Var.k) || z.v0.h4())) {
                return;
            }
        }
        if (wtb.j) {
            wtb.j = false;
            pl.r(wtb.l);
        }
        if (wtb.k) {
            return;
        }
        wtb.k = true;
        pl.f3(wtb.m, Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
