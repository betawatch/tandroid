// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lle implements SensorEventListener {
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
            yle.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            yle.h = ceil;
        }
        if (ceil > yle.q) {
            if (yle.k) {
                yle.k = false;
                nm.r(yle.m);
            }
            if (yle.j) {
                return;
            }
            yle.j = true;
            nm.i3(yle.l, Math.abs(yle.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            dc7 dc7Var = x.y0;
            if (dc7Var != null && (dc7.f5(dc7Var.k) || x.y0.u4())) {
                return;
            }
        }
        if (yle.j) {
            yle.j = false;
            nm.r(yle.l);
        }
        if (yle.k) {
            return;
        }
        yle.k = true;
        nm.i3(yle.m, Math.abs(yle.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
