// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class txb implements SensorEventListener {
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
            gyb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            gyb.h = ceil;
        }
        if (ceil > gyb.q) {
            if (gyb.k) {
                gyb.k = false;
                bm.r(gyb.m);
            }
            if (gyb.j) {
                return;
            }
            gyb.j = true;
            bm.g3(gyb.l, Math.abs(gyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.I()) {
                return;
            }
            db7 db7Var = y.v0;
            if (db7Var != null && (db7.T4(db7Var.k) || y.v0.i4())) {
                return;
            }
        }
        if (gyb.j) {
            gyb.j = false;
            bm.r(gyb.l);
        }
        if (gyb.k) {
            return;
        }
        gyb.k = true;
        bm.g3(gyb.m, Math.abs(gyb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
