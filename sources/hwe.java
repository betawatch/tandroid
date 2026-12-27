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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hwe extends FrameLayout implements SensorEventListener {
    public static final Object r0 = new Object();
    public final boolean H;
    public final float[] I;
    public final float[] J;
    public final qwe K;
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
    public dwe b;
    public boolean b0;
    public int c;
    public long c0;
    public cc9 d;
    public boolean d0;
    public final me2 e;
    public boolean e0;
    public final gwe f;
    public ValueAnimator f0;
    public float g0;
    public final xa1 h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public final fwe n;
    public int n0;
    public final e2b o0;
    public float p0;
    public float q0;
    public final brb r;
    public final f0e s;
    public final float[] w;
    public final SensorManager x;
    public final Sensor y;

    public hwe(Context context, int i, int i2) {
        super(context);
        this.s = new f0e((byte) 3);
        this.w = new float[8];
        this.I = new float[9];
        this.J = new float[3];
        this.K = new qwe();
        this.M = -0.22f;
        this.N = -0.28f;
        this.T = -1;
        this.i0 = 1.0f;
        this.k0 = Float.NaN;
        this.l0 = Float.NaN;
        this.o0 = new e2b((Object) this, (byte) 18);
        this.c = i;
        boolean z = false;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setCameraDistance(an.M(4800.0f));
        y4h.b(this, 0.02f, 1.2f);
        me2 me2Var = new me2(this, context);
        this.e = me2Var;
        addView(me2Var, hyg.e(-1, -1, 17));
        gwe gweVar = new gwe(context);
        this.f = gweVar;
        gweVar.setPadding(2, 2, 2, 2);
        gweVar.setLayerType(2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(-2, -2, -2, -2);
        me2Var.addView(gweVar, layoutParams);
        xa1 xa1Var = new xa1(this, context);
        this.h = xa1Var;
        gweVar.addView(xa1Var, hyg.e(-1, -1, 17));
        fwe fweVar = new fwe(this, context);
        this.n = fweVar;
        gweVar.addView(fweVar, hyg.e(-1, -1, 17));
        brb brbVar = new brb((byte) 8, context, this);
        this.r = brbVar;
        brbVar.setClipChildren(false);
        brbVar.setClipToPadding(false);
        brbVar.setLayerType(2, null);
        brbVar.setPivotX(0.0f);
        brbVar.setPivotY(0.0f);
        gweVar.addView(brbVar, hyg.e(q28.G5, q28.i3, 51));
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
        ewe eweVar = new ewe(this, b);
        if (dwe.j0 && dwe.p0.get(Integer.valueOf(i)) != null) {
            this.b = new dwe(context.getApplicationContext(), i, i2, eweVar);
        } else {
            me2Var.setVisibility(4);
            dwe.l0.postRunnable(new lp1(this, context, i, i2, eweVar));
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
        w50.p(1.2f, this.f0);
        this.f0.addUpdateListener(new c12(this, f, f2, (byte) 10));
        this.f0.addListener(new ooe(this, (byte) 9));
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
        fwe fweVar = this.n;
        if (z2 != z) {
            this.a = z;
            this.r.invalidate();
            fweVar.invalidate();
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
            dwe dweVar = this.b;
            if (dweVar != null) {
                float[] fArr2 = dweVar.n;
                float[] fArr3 = dweVar.m;
                float[] fArr4 = dweVar.k;
                float[] fArr5 = dweVar.l;
                int[] iArr = dweVar.o;
                dweVar.r = z;
                float[] fArr6 = dweVar.i;
                if (z) {
                    fArr = fArr5;
                } else {
                    fArr = fArr4;
                    fArr4 = fArr5;
                }
                f0e f0eVar = this.s;
                f0eVar.getClass();
                int i = 0;
                while (i < fArr6.length / 2) {
                    int i2 = i << 1;
                    float f5 = (fArr6[i2 + 1] * (-1.212122f)) + 0.618561f;
                    float f6 = ((fArr6[i2] * 2.0f) - 1.0f) * 1.0f;
                    float f7 = f0eVar.f(-0.0125f, f5, f6, width, height, fArr, i2);
                    float[] fArr7 = fArr;
                    float[] fArr8 = fArr4;
                    fArr3[i] = (f7 + f0eVar.f(0.0125f, f5, f6, width, height, fArr8, i2)) * 0.5f;
                    i++;
                    f0eVar = f0eVar;
                    fArr4 = fArr8;
                    fArr6 = fArr6;
                    iArr = iArr;
                    fArr = fArr7;
                }
                int[] iArr2 = iArr;
                dweVar.q = width / 336.0f;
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
            me2 me2Var = this.e;
            int width2 = me2Var.getWidth();
            int height2 = me2Var.getHeight();
            if (width2 != 0 && height2 != 0) {
                float[] fArr9 = (float[]) me2Var.b;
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
                me2Var.c = ((Matrix) me2Var.d).setPolyToPoly(fArr9, 0, this.w, 0, 4);
                me2Var.invalidate();
            }
        }
        dwe dweVar2 = this.b;
        if (dweVar2 != null) {
            dweVar2.n(f3, f4);
        }
        this.h.invalidate();
        fweVar.invalidate();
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
                e2b e2bVar = this.o0;
                removeCallbacks(e2bVar);
                if (!z) {
                    sensorManager.unregisterListener(this);
                    return;
                }
                this.c0 = 0L;
                Sensor sensor = this.y;
                if (sensor != null) {
                    sensorManager.registerListener(this, sensor, 1);
                }
                postOnAnimation(e2bVar);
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
        qwe qweVar = this.K;
        qweVar.a = false;
        qweVar.h = 0L;
        qweVar.i = 0L;
        qweVar.j = 0L;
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
                    this.M = c(wr1.f(sensorEvent.values[1], f, -0.75f, this.M), -0.82f, 0.82f);
                    this.N = c(w50.y(sensorEvent.values[0], f, -0.75f, this.N), -0.82f, 0.82f);
                }
            }
            this.c0 = sensorEvent.timestamp;
        }
        float f2 = ((-this.N) / 0.82f) * 15.0f;
        float f3 = (this.M / 0.82f) * 15.0f;
        long j = sensorEvent.timestamp;
        qwe qweVar = this.K;
        qweVar.getClass();
        if (Float.isNaN(f2) || Float.isInfinite(f2) || Float.isNaN(f3) || Float.isInfinite(f3)) {
            return;
        }
        qweVar.b = f2;
        qweVar.c = f3;
        qweVar.i = j;
        if (!qweVar.a) {
            qweVar.a = true;
            qweVar.d = f2;
            qweVar.e = f3;
            qweVar.f = f2;
            qweVar.g = f3;
            qweVar.h = j;
            return;
        }
        float f4 = f2 - qweVar.f;
        float f5 = f3 - qweVar.g;
        if ((f5 * f5) + (f4 * f4) > 1.265625f) {
            qweVar.f = f2;
            qweVar.g = f3;
            qweVar.h = j;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        brb brbVar = this.r;
        brbVar.setScaleX(i / an.M(336.0f));
        brbVar.setScaleY(i2 / an.M(205.0f));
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
            postDelayed(new ewe(this, objArr == true ? 1 : 0), Math.max(0L, 80 - (motionEvent.getEventTime() - motionEvent.getDownTime())));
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
                    this.S = c(dd9.d(x, this.U, 0.03f, f2), f2 - 32.0f, f2 + 32.0f);
                    float f3 = this.W;
                    this.R = c(dd9.d(y, this.V, 0.03f, f3), f3 - 22.0f, f3 + 22.0f);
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
        fwe fweVar = this.n;
        hwe hweVar = fweVar.b;
        hweVar.c = i;
        dwe dweVar = hweVar.b;
        if (dweVar != null) {
            dweVar.m(i);
        }
        fweVar.invalidate();
    }

    public void setHasCardNumber(boolean z) {
        fwe fweVar = this.n;
        fweVar.a = z;
        fweVar.invalidate();
    }

    public void setStickerStyle(float[] fArr) {
        xa1 xa1Var = this.h;
        xa1Var.b = fArr;
        this.e.invalidate();
        xa1Var.invalidate();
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
