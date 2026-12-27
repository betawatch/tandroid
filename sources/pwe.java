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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pwe implements SensorEventListener {
    public static pwe K;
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
    public final owe J = new owe(this);

    public pwe(Context context) {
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
        int i3 = q28.M1;
        if (rotation == 1) {
            i = 129;
            i3 = 2;
        } else {
            i = q28.N1;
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
        float y = cz6.y((float) Math.IEEEremainder(fArr4[2] - this.x, 6.283185307179586d), 0.45f, 1.0f, -1.0f);
        float y2 = cz6.y((float) Math.IEEEremainder(fArr4[1] - this.w, 6.283185307179586d), 0.45f, 1.0f, -1.0f);
        float f = this.H;
        this.H = jl4.z(y, f, 0.12f, f);
        float f2 = this.I;
        this.I = jl4.z(y2, f2, 0.12f, f2);
        Iterator it = this.e.keySet().iterator();
        while (it.hasNext()) {
            ((View) it.next()).invalidate();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
