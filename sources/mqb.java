// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mqb implements SensorEventListener {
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
            brb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            brb.h = ceil;
        }
        if (ceil > brb.q) {
            if (brb.k) {
                brb.k = false;
                hm.r(brb.m);
            }
            if (brb.j) {
                return;
            }
            brb.j = true;
            hm.d3(brb.l, Math.abs(brb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController z = MediaController.z();
        if (z.J) {
            if (z.I()) {
                return;
            }
            s67 s67Var = z.v0;
            if (s67Var != null && (s67.Q4(s67Var.k) || z.v0.g4())) {
                return;
            }
        }
        if (brb.j) {
            brb.j = false;
            hm.r(brb.l);
        }
        if (brb.k) {
            return;
        }
        brb.k = true;
        hm.d3(brb.m, Math.abs(brb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
