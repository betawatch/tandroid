// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bqb implements SensorEventListener {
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
            pqb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            pqb.h = ceil;
        }
        if (ceil > pqb.q) {
            if (pqb.k) {
                pqb.k = false;
                gl.r(pqb.m);
            }
            if (pqb.j) {
                return;
            }
            pqb.j = true;
            gl.e3(pqb.l, Math.abs(pqb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            y57 y57Var = z.v0;
            if (y57Var != null && (y57.Q4(y57Var.k) || z.v0.g4())) {
                return;
            }
        }
        if (pqb.j) {
            pqb.j = false;
            gl.r(pqb.l);
        }
        if (pqb.k) {
            return;
        }
        pqb.k = true;
        gl.e3(pqb.m, Math.abs(pqb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
