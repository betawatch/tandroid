// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rxb implements SensorEventListener {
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
            eyb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            eyb.h = ceil;
        }
        if (ceil > eyb.q) {
            if (eyb.k) {
                eyb.k = false;
                bm.r(eyb.m);
            }
            if (eyb.j) {
                return;
            }
            eyb.j = true;
            bm.g3(eyb.l, Math.abs(eyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.I()) {
                return;
            }
            bb7 bb7Var = y.v0;
            if (bb7Var != null && (bb7.T4(bb7Var.k) || y.v0.i4())) {
                return;
            }
        }
        if (eyb.j) {
            eyb.j = false;
            bm.r(eyb.l);
        }
        if (eyb.k) {
            return;
        }
        eyb.k = true;
        bm.g3(eyb.m, Math.abs(eyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
