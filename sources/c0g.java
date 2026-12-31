// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class c0g extends FrameLayout implements SensorEventListener {
    public static final Object r0 = new Object();
    public final boolean H;
    public final float[] I;
    public final float[] J;
    public final l0g K;
    public final int L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public int T;
    public float U;
    public float V;
    public float W;
    public boolean a;
    public float a0;
    public yzf b;
    public boolean b0;
    public int c;
    public long c0;
    public q09 d;
    public boolean d0;
    public final ya2 e;
    public boolean e0;
    public final b0g f;
    public ValueAnimator f0;
    public float g0;
    public final i91 h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public final a0g n;
    public int n0;
    public final o6a o0;
    public float p0;
    public float q0;
    public final kna r;
    public final o4f s;
    public final float[] w;
    public final SensorManager x;
    public final Sensor y;

    public c0g(Context context, int i, int i2) {
        super(context);
        this.s = new o4f((byte) 3);
        this.w = new float[8];
        this.I = new float[9];
        this.J = new float[3];
        this.K = new l0g();
        this.M = -0.22f;
        this.N = -0.28f;
        this.T = -1;
        this.i0 = 1.0f;
        this.k0 = Float.NaN;
        this.l0 = Float.NaN;
        this.o0 = new o6a(this, (byte) 23);
        this.c = i;
        boolean z = false;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setCameraDistance(pm.M(4800.0f));
        u8i.b(this, 0.02f, 1.2f);
        ya2 ya2Var = new ya2(this, context);
        this.e = ya2Var;
        addView(ya2Var, g2i.e(-1, -1, 17));
        b0g b0gVar = new b0g(context);
        this.f = b0gVar;
        b0gVar.setPadding(2, 2, 2, 2);
        b0gVar.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(-2, -2, -2, -2);
        ya2Var.addView(b0gVar, layoutParams);
        i91 i91Var = new i91(this, context);
        this.h = i91Var;
        b0gVar.addView(i91Var, g2i.e(-1, -1, 17));
        a0g a0gVar = new a0g(this, context);
        this.n = a0gVar;
        b0gVar.addView(a0gVar, g2i.e(-1, -1, 17));
        kna knaVar = new kna((byte) 14, context, this);
        this.r = knaVar;
        knaVar.setClipChildren(false);
        knaVar.setClipToPadding(false);
        knaVar.setLayerType(2, null);
        knaVar.setPivotX(0.0f);
        knaVar.setPivotY(0.0f);
        b0gVar.addView(knaVar, g2i.e(ws7.G5, ws7.i3, 51));
        this.L = ViewConfiguration.get(context).getScaledTouchSlop();
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.x = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        defaultSensor = defaultSensor == null ? sensorManager.getDefaultSensor(4) : defaultSensor;
        this.y = defaultSensor;
        byte b = 1;
        if (defaultSensor != null && defaultSensor.getType() != 4) {
            z = true;
        }
        this.H = z;
        zzf zzfVar = new zzf(this, b);
        if (yzf.j0 && yzf.p0.get(Integer.valueOf(i)) != null) {
            this.b = new yzf(context.getApplicationContext(), i, i2, zzfVar);
        } else {
            ya2Var.setVisibility(4);
            yzf.l0.postRunnable(new hn1(this, context, i, i2, zzfVar));
        }
    }

    public static float c(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
            this.f0 = null;
        }
        float f = this.R;
        float f2 = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f0 = ofFloat;
        ofFloat.setDuration(600L);
        c50.p(1.2f, this.f0);
        byte b = 11;
        this.f0.addUpdateListener(new hy1(this, f, f2, b));
        this.f0.addListener(new jsf(this, b));
        this.f0.start();
    }

    public final void b(float f, float f2) {
        float[] fArr;
        this.g0 = f;
        this.j0 = f2;
        float f3 = f + this.p0;
        float f4 = f2 + this.q0;
        boolean z = Math.cos(Math.toRadians((double) f4)) * Math.cos(Math.toRadians((double) f3)) < 0.0d;
        boolean z2 = this.a;
        a0g a0gVar = this.n;
        if (z2 != z) {
            this.a = z;
            this.r.invalidate();
            a0gVar.invalidate();
        }
        int width = getWidth();
        int height = getHeight();
        if (this.k0 == f3 && this.l0 == f4 && this.m0 == width && this.n0 == height) {
            return;
        }
        this.k0 = f3;
        this.l0 = f4;
        this.m0 = width;
        this.n0 = height;
        if (width > 0 && height > 0) {
            this.s.e(width, height, f3, f4, z, this.w);
            yzf yzfVar = this.b;
            if (yzfVar != null) {
                float[] fArr2 = yzfVar.n;
                float[] fArr3 = yzfVar.m;
                float[] fArr4 = yzfVar.k;
                float[] fArr5 = yzfVar.l;
                int[] iArr = yzfVar.o;
                yzfVar.r = z;
                float[] fArr6 = yzfVar.i;
                if (z) {
                    fArr = fArr5;
                } else {
                    fArr = fArr4;
                    fArr4 = fArr5;
                }
                o4f o4fVar = this.s;
                o4fVar.getClass();
                int i = 0;
                while (i < fArr6.length / 2) {
                    int i2 = i << 1;
                    float f5 = (fArr6[i2 + 1] * (-1.212122f)) + 0.618561f;
                    float f6 = ((fArr6[i2] * 2.0f) - 1.0f) * 1.0f;
                    float f7 = o4fVar.f(-0.0125f, f5, f6, width, height, fArr, i2);
                    float[] fArr7 = fArr;
                    float[] fArr8 = fArr4;
                    fArr3[i] = (f7 + o4fVar.f(0.0125f, f5, f6, width, height, fArr8, i2)) * 0.5f;
                    i++;
                    o4fVar = o4fVar;
                    fArr4 = fArr8;
                    fArr6 = fArr6;
                    iArr = iArr;
                    fArr = fArr7;
                }
                int[] iArr2 = iArr;
                yzfVar.q = width / 336.0f;
                int i3 = 0;
                while (i3 < 76) {
                    int i4 = i3 + 1;
                    fArr2[i3] = (fArr3[i3] + fArr3[i4 % 76]) * 0.5f;
                    iArr2[i3] = i3;
                    i3 = i4;
                }
                for (int i5 = 1; i5 < 76; i5++) {
                    int i6 = iArr2[i5];
                    int i7 = i5 - 1;
                    while (i7 >= 0) {
                        int i8 = iArr2[i7];
                        if (fArr2[i8] < fArr2[i6]) {
                            iArr2[i7 + 1] = i8;
                            i7--;
                        }
                    }
                    iArr2[i7 + 1] = i6;
                }
            }
            ya2 ya2Var = this.e;
            int width2 = ya2Var.getWidth();
            int height2 = ya2Var.getHeight();
            if (width2 != 0 && height2 != 0) {
                float[] fArr9 = (float[]) ya2Var.b;
                fArr9[0] = 0.0f;
                fArr9[1] = 0.0f;
                float f8 = width2;
                fArr9[2] = f8;
                fArr9[3] = 0.0f;
                fArr9[4] = f8;
                float f9 = height2;
                fArr9[5] = f9;
                fArr9[6] = 0.0f;
                fArr9[7] = f9;
                ya2Var.c = ((Matrix) ya2Var.d).setPolyToPoly(fArr9, 0, this.w, 0, 4);
                ya2Var.invalidate();
            }
        }
        yzf yzfVar2 = this.b;
        if (yzfVar2 != null) {
            yzfVar2.n(f3, f4);
        }
        this.h.invalidate();
        a0gVar.invalidate();
    }

    public final void d(int i, MotionEvent motionEvent) {
        this.T = motionEvent.getPointerId(i);
        this.U = motionEvent.getX(i);
        this.V = motionEvent.getY(i);
        this.W = this.R;
        this.a0 = this.S;
    }

    public final void e() {
        SensorManager sensorManager = this.x;
        if (sensorManager != null) {
            boolean z = this.d0 && isShown() && getWindowVisibility() == 0 && hasWindowFocus();
            if (this.e0 != z) {
                this.e0 = z;
                o6a o6aVar = this.o0;
                removeCallbacks(o6aVar);
                if (!z) {
                    sensorManager.unregisterListener(this);
                    return;
                }
                this.c0 = 0L;
                Sensor sensor = this.y;
                if (sensor != null) {
                    sensorManager.registerListener(this, sensor, 1);
                }
                postOnAnimation(o6aVar);
            }
        }
    }

    public float getCardRotationX() {
        return this.g0;
    }

    public float getCardRotationY() {
        return this.j0;
    }

    public FrameLayout getFrontFace() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0 = true;
        this.c0 = 0L;
        l0g l0gVar = this.K;
        l0gVar.a = false;
        l0gVar.h = 0L;
        l0gVar.i = 0L;
        l0gVar.j = 0L;
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = 0.0f;
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.d0 = false;
        e();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
            this.f0 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.round(size / 1.64f), TLObject.FLAG_30));
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.H) {
            float[] fArr = sensorEvent.values;
            float[] fArr2 = this.I;
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = this.J;
            SensorManager.getOrientation(fArr2, fArr3);
            if (Float.isNaN(fArr3[1]) || Float.isNaN(fArr3[2])) {
                return;
            }
            this.M = c((float) Math.sin(fArr3[2]), -0.82f, 0.82f);
            this.N = c(-((float) Math.sin(fArr3[1])), -0.82f, 0.82f);
        } else {
            if (this.c0 != 0) {
                float f = (sensorEvent.timestamp - r4) * 1.0E-9f;
                if (f > 0.0f && f < 0.1f) {
                    this.M = c(vp1.f(sensorEvent.values[1], f, -0.75f, this.M), -0.82f, 0.82f);
                    this.N = c(c50.y(sensorEvent.values[0], f, -0.75f, this.N), -0.82f, 0.82f);
                }
            }
            this.c0 = sensorEvent.timestamp;
        }
        float f2 = ((-this.N) / 0.82f) * 15.0f;
        float f3 = (this.M / 0.82f) * 15.0f;
        long j = sensorEvent.timestamp;
        l0g l0gVar = this.K;
        l0gVar.getClass();
        if (Float.isNaN(f2) || Float.isInfinite(f2) || Float.isNaN(f3) || Float.isInfinite(f3)) {
            return;
        }
        l0gVar.b = f2;
        l0gVar.c = f3;
        l0gVar.i = j;
        if (!l0gVar.a) {
            l0gVar.a = true;
            l0gVar.d = f2;
            l0gVar.e = f3;
            l0gVar.f = f2;
            l0gVar.g = f3;
            l0gVar.h = j;
            return;
        }
        float f4 = f2 - l0gVar.f;
        float f5 = f3 - l0gVar.g;
        if ((f5 * f5) + (f4 * f4) > 1.265625f) {
            l0gVar.f = f2;
            l0gVar.g = f3;
            l0gVar.h = j;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        kna knaVar = this.r;
        knaVar.setScaleX(i / pm.M(336.0f));
        knaVar.setScaleY(i2 / pm.M(205.0f));
        b(this.g0, this.j0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        Object[] objArr = 0;
        if (actionMasked == 0) {
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f0.cancel();
                this.f0 = null;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            d(0, motionEvent);
            this.b0 = false;
            setPressed(true);
            return true;
        }
        if (actionMasked == 1) {
            this.T = -1;
            getParent().requestDisallowInterceptTouchEvent(false);
            setPressed(false);
            if (this.b0) {
                a();
                return true;
            }
            postDelayed(new zzf(this, objArr == true ? 1 : 0), Math.max(0L, 80 - (motionEvent.getEventTime() - motionEvent.getDownTime())));
            return true;
        }
        if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.T);
            if (findPointerIndex >= 0) {
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                float abs = Math.abs(x - this.U);
                float f = this.L;
                if (abs > f || Math.abs(y - this.V) > f) {
                    this.b0 = true;
                    setPressed(false);
                }
                if (this.b0) {
                    float f2 = this.a0;
                    this.S = c(dd8.u(x, this.U, 0.03f, f2), f2 - 32.0f, f2 + 32.0f);
                    float f3 = this.W;
                    this.R = c(dd8.u(y, this.V, 0.03f, f3), f3 - 22.0f, f3 + 22.0f);
                }
            }
        } else if (actionMasked == 3) {
            this.T = -1;
            getParent().requestDisallowInterceptTouchEvent(false);
            setPressed(false);
            if (this.b0) {
                a();
                return true;
            }
        } else {
            if (actionMasked == 5) {
                d(motionEvent.getActionIndex(), motionEvent);
                this.b0 = true;
                setPressed(false);
                return true;
            }
            if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.T) {
                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                    if (i != motionEvent.getActionIndex()) {
                        d(i, motionEvent);
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        e();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        e();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        e();
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public void setAdditionalTilt(float f) {
        float f2 = this.h0;
        if (f2 == f) {
            return;
        }
        float f3 = (this.g0 + f) - f2;
        this.h0 = f;
        b(f3, this.j0);
    }

    public void setCardIcon(int i) {
        a0g a0gVar = this.n;
        c0g c0gVar = a0gVar.b;
        c0gVar.c = i;
        yzf yzfVar = c0gVar.b;
        if (yzfVar != null) {
            yzfVar.m(i);
        }
        a0gVar.invalidate();
    }

    public void setHasCardNumber(boolean z) {
        a0g a0gVar = this.n;
        a0gVar.a = z;
        a0gVar.invalidate();
    }

    public void setStickerStyle(float[] fArr) {
        i91 i91Var = this.h;
        i91Var.b = fArr;
        this.e.invalidate();
        i91Var.invalidate();
        this.n.invalidate();
    }

    public void setUseGyroscope(float f) {
        if (this.i0 == f) {
            return;
        }
        this.i0 = f;
        b((this.P * f) + this.R + this.h0, (this.Q * f) + this.S);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
