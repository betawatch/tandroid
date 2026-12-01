// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rsb implements SensorEventListener {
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
            etb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            etb.h = ceil;
        }
        if (ceil > etb.q) {
            if (etb.k) {
                etb.k = false;
                gl.r(etb.m);
            }
            if (etb.j) {
                return;
            }
            etb.j = true;
            gl.e3(etb.l, Math.abs(etb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            z77 z77Var = z.v0;
            if (z77Var != null && (z77.Q4(z77Var.k) || z.v0.g4())) {
                return;
            }
        }
        if (etb.j) {
            etb.j = false;
            gl.r(etb.l);
        }
        if (etb.k) {
            return;
        }
        etb.k = true;
        gl.e3(etb.m, Math.abs(etb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
