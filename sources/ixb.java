// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ixb implements SensorEventListener {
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
            vxb.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            vxb.h = ceil;
        }
        if (ceil > vxb.q) {
            if (vxb.k) {
                vxb.k = false;
                bm.r(vxb.m);
            }
            if (vxb.j) {
                return;
            }
            vxb.j = true;
            bm.g3(vxb.l, Math.abs(vxb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController y = MediaController.y();
        if (y.J) {
            if (y.I()) {
                return;
            }
            xa7 xa7Var = y.v0;
            if (xa7Var != null && (xa7.T4(xa7Var.k) || y.v0.i4())) {
                return;
            }
        }
        if (vxb.j) {
            vxb.j = false;
            bm.r(vxb.l);
        }
        if (vxb.k) {
            return;
        }
        vxb.k = true;
        bm.g3(vxb.m, Math.abs(vxb.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
