// default package

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jcd implements SensorEventListener {
    public static jcd K;
    public float H;
    public float I;
    public final SensorManager a;
    public final Sensor b;
    public final WindowManager c;
    public boolean r;
    public boolean s;
    public float w;
    public float x;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final WeakHashMap e = new WeakHashMap();
    public final float[] f = new float[9];
    public final float[] h = new float[9];
    public final float[] n = new float[3];
    public int y = -1;
    public final icd J = new icd(this);

    public jcd(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.a = sensorManager;
        this.c = (WindowManager) context.getSystemService("window");
        Sensor defaultSensor = sensorManager == null ? null : sensorManager.getDefaultSensor(15);
        if (defaultSensor == null && sensorManager != null) {
            defaultSensor = sensorManager.getDefaultSensor(11);
        }
        this.b = defaultSensor;
    }

    public final void a() {
        if (this.r) {
            this.a.unregisterListener(this);
        }
        this.s = false;
        this.r = false;
        this.d.removeCallbacks(this.J);
        this.I = 0.0f;
        this.H = 0.0f;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.c.getDefaultDisplay().getRotation();
        int i2 = this.y;
        if (i2 != rotation) {
            this.s = false;
            this.y = rotation;
        } else {
            rotation = i2;
        }
        int i3 = v18.M1;
        if (rotation == 1) {
            i = 129;
            i3 = 2;
        } else {
            i = v18.N1;
            if (rotation != 2) {
                if (rotation == 3) {
                    i3 = 130;
                    i = 1;
                } else {
                    i = 2;
                    i3 = 1;
                }
            }
        }
        float[] fArr3 = this.h;
        SensorManager.remapCoordinateSystem(fArr2, i3, i, fArr3);
        float[] fArr4 = this.n;
        SensorManager.getOrientation(fArr3, fArr4);
        if (Float.isNaN(fArr4[1]) || Float.isNaN(fArr4[2])) {
            return;
        }
        if (!this.s) {
            this.w = fArr4[1];
            this.x = fArr4[2];
            this.s = true;
        }
        float x = ny6.x((float) Math.IEEEremainder(fArr4[2] - this.x, 6.283185307179586d), 0.45f, 1.0f, -1.0f);
        float x2 = ny6.x((float) Math.IEEEremainder(fArr4[1] - this.w, 6.283185307179586d), 0.45f, 1.0f, -1.0f);
        float f = this.H;
        this.H = nk4.z(x, f, 0.12f, f);
        float f2 = this.I;
        this.I = nk4.z(x2, f2, 0.12f, f2);
        Iterator it = this.e.keySet().iterator();
        while (it.hasNext()) {
            ((View) it.next()).invalidate();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
