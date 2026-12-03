// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            xtb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            xtb.h = ceil;
        }
        if (ceil > xtb.q) {
            if (xtb.k) {
                xtb.k = false;
                ol.r(xtb.m);
            }
            if (xtb.j) {
                return;
            }
            xtb.j = true;
            ol.e3(xtb.l, Math.abs(xtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.H()) {
                return;
            }
            t87 t87Var = y.v0;
            if (t87Var != null && (t87.Q4(t87Var.k) || y.v0.g4())) {
                return;
            }
        }
        if (xtb.j) {
            xtb.j = false;
            ol.r(xtb.l);
        }
        if (xtb.k) {
            return;
        }
        xtb.k = true;
        ol.e3(xtb.m, Math.abs(xtb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
