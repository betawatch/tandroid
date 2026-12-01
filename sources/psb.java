// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class psb implements SensorEventListener {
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
            ctb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            ctb.h = ceil;
        }
        if (ceil > ctb.q) {
            if (ctb.k) {
                ctb.k = false;
                gl.r(ctb.m);
            }
            if (ctb.j) {
                return;
            }
            ctb.j = true;
            gl.e3(ctb.l, Math.abs(ctb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            a87 a87Var = z.v0;
            if (a87Var != null && (a87.Q4(a87Var.k) || z.v0.g4())) {
                return;
            }
        }
        if (ctb.j) {
            ctb.j = false;
            gl.r(ctb.l);
        }
        if (ctb.k) {
            return;
        }
        ctb.k = true;
        gl.e3(ctb.m, Math.abs(ctb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
