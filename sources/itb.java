// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class itb implements SensorEventListener {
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
                ol.r(wtb.m);
            }
            if (wtb.j) {
                return;
            }
            wtb.j = true;
            ol.e3(wtb.l, Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.H()) {
                return;
            }
            s87 s87Var = y.v0;
            if (s87Var != null && (s87.Q4(s87Var.k) || y.v0.g4())) {
                return;
            }
        }
        if (wtb.j) {
            wtb.j = false;
            ol.r(wtb.l);
        }
        if (wtb.k) {
            return;
        }
        wtb.k = true;
        ol.e3(wtb.m, Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
