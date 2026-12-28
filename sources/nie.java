// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nie implements SensorEventListener {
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
            aje.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            aje.h = ceil;
        }
        if (ceil > aje.q) {
            if (aje.k) {
                aje.k = false;
                nm.r(aje.m);
            }
            if (aje.j) {
                return;
            }
            aje.j = true;
            nm.i3(aje.l, Math.abs(aje.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            xa7 xa7Var = x.y0;
            if (xa7Var != null && (xa7.e5(xa7Var.k) || x.y0.t4())) {
                return;
            }
        }
        if (aje.j) {
            aje.j = false;
            nm.r(aje.l);
        }
        if (aje.k) {
            return;
        }
        aje.k = true;
        nm.i3(aje.m, Math.abs(aje.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
