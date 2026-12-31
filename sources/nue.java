// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nue implements SensorEventListener {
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
            ave.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            ave.h = ceil;
        }
        if (ceil > ave.q) {
            if (ave.k) {
                ave.k = false;
                pm.r(ave.m);
            }
            if (ave.j) {
                return;
            }
            ave.j = true;
            pm.i3(ave.l, Math.abs(ave.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            z77 z77Var = x.y0;
            if (z77Var != null && (z77.f5(z77Var.k) || x.y0.u4())) {
                return;
            }
        }
        if (ave.j) {
            ave.j = false;
            pm.r(ave.l);
        }
        if (ave.k) {
            return;
        }
        ave.k = true;
        pm.i3(ave.m, Math.abs(ave.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
