// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pxb implements SensorEventListener {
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
            cyb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            cyb.h = ceil;
        }
        if (ceil > cyb.q) {
            if (cyb.k) {
                cyb.k = false;
                bm.r(cyb.m);
            }
            if (cyb.j) {
                return;
            }
            cyb.j = true;
            bm.g3(cyb.l, Math.abs(cyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.I()) {
                return;
            }
            ab7 ab7Var = y.v0;
            if (ab7Var != null && (ab7.T4(ab7Var.k) || y.v0.i4())) {
                return;
            }
        }
        if (cyb.j) {
            cyb.j = false;
            bm.r(cyb.l);
        }
        if (cyb.k) {
            return;
        }
        cyb.k = true;
        bm.g3(cyb.m, Math.abs(cyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
