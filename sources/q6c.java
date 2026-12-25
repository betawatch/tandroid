// default package

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q6c implements SensorEventListener {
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
            d7c.h = 1.0f;
        } else {
            ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
            d7c.h = ceil;
        }
        if (ceil > d7c.q) {
            if (d7c.k) {
                d7c.k = false;
                cn.r(d7c.m);
            }
            if (d7c.j) {
                return;
            }
            d7c.j = true;
            cn.h3(d7c.l, Math.abs(d7c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
            return;
        }
        MediaController x = MediaController.x();
        if (x.M) {
            if (x.I()) {
                return;
            }
            qh7 qh7Var = x.y0;
            if (qh7Var != null && (qh7.d5(qh7Var.k) || x.y0.s4())) {
                return;
            }
        }
        if (d7c.j) {
            d7c.j = false;
            cn.r(d7c.l);
        }
        if (d7c.k) {
            return;
        }
        d7c.k = true;
        cn.h3(d7c.m, Math.abs(d7c.i - SystemClock.elapsedRealtime()) < 12000 ? 12000L : 1800L);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
