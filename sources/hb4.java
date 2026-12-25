// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class hb4 extends FrameLayout {
    public static final List u0 = Arrays.asList(-90, 0, 90, Integer.valueOf(v28.J2));
    public boolean H;
    public boolean I;
    public boolean J;
    public fb4 K;
    public PointF L;
    public gb4 M;
    public final cb4 N;
    public final UUID O;
    public boolean P;
    public int Q;
    public int R;
    public l53 S;
    public float T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int W;
    public final t71 a;
    public int a0;
    public float b;
    public final cb4 b0;
    public float c;
    public final cb4 c0;
    public float d;
    public int d0;
    public float e;
    public int e0;
    public float f;
    public ValueAnimator f0;
    public ValueAnimator g0;
    public float h;
    public boolean h0;
    public boolean i0;
    public final float[] j0;
    public final float[] k0;
    public final float[] l0;
    public float m0;
    public boolean n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public boolean r;
    public FrameLayout r0;
    public boolean s;
    public float s0;
    public ValueAnimator t0;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v0, types: [cb4] */
    /* JADX WARN: Type inference failed for: r0v2, types: [cb4] */
    /* JADX WARN: Type inference failed for: r1v1, types: [cb4] */
    public hb4(Context context, PointF pointF) {
        super(context);
        this.a = new t71(this);
        final byte b = 0;
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.N = new Runnable(this) { // from class: cb4
            public final /* synthetic */ hb4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                hb4 hb4Var = this.b;
                switch (b2) {
                    case 0:
                        hb4Var.J = true;
                        if (hb4Var.K != null) {
                            try {
                                hb4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            hb4Var.K.A(hb4Var);
                            break;
                        }
                        break;
                    case 1:
                        hb4Var.n();
                        break;
                    default:
                        hb4Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.P = true;
        this.Q = 0;
        this.R = -1;
        this.W = 0;
        this.a0 = 0;
        this.b0 = new Runnable(this) { // from class: cb4
            public final /* synthetic */ hb4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                hb4 hb4Var = this.b;
                switch (b22) {
                    case 0:
                        hb4Var.J = true;
                        if (hb4Var.K != null) {
                            try {
                                hb4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            hb4Var.K.A(hb4Var);
                            break;
                        }
                        break;
                    case 1:
                        hb4Var.n();
                        break;
                    default:
                        hb4Var.o();
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.c0 = new Runnable(this) { // from class: cb4
            public final /* synthetic */ hb4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                hb4 hb4Var = this.b;
                switch (b22) {
                    case 0:
                        hb4Var.J = true;
                        if (hb4Var.K != null) {
                            try {
                                hb4Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            hb4Var.K.A(hb4Var);
                            break;
                        }
                        break;
                    case 1:
                        hb4Var.n();
                        break;
                    default:
                        hb4Var.o();
                        break;
                }
            }
        };
        this.j0 = new float[2];
        this.k0 = new float[2];
        this.l0 = new float[2];
        this.m0 = 1.0f;
        this.q0 = false;
        this.s0 = 1.0f;
        this.O = UUID.randomUUID();
        this.L = pointF;
    }

    public gb4 a() {
        mk9 mk9Var = new mk9(this, getContext(), (byte) 0);
        mk9Var.r = new RectF();
        return mk9Var;
    }

    public final float b() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()));
    }

    public final boolean c(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        fb4 fb4Var;
        fb4 fb4Var2;
        fb4 fb4Var3;
        fb4 fb4Var4;
        if (getParent() != null) {
            float scaleX = ((View) getParent()).getScaleX();
            if (z) {
                f5 = (f + f3) / 2.0f;
                f6 = (f2 + f4) / 2.0f;
            } else {
                f5 = f;
                f6 = f2;
            }
            float f7 = (f5 - this.f) / scaleX;
            float f8 = (f6 - this.h) / scaleX;
            if (((float) Math.hypot(f7, f8)) > (this.n ? 6.0f : 16.0f) || z) {
                cn.r(this.N);
                e(f7, f8);
                if (z) {
                    float a = hgf.a(f, f2, f3, f4);
                    float a2 = hgf.a(this.b, this.c, this.d, this.e);
                    if (a2 > 0.0f) {
                        j(a / a2);
                    }
                    f(this.n0 + ((float) Math.toDegrees(Math.atan2(f2 - f4, f - f3) - Math.atan2(this.c - this.e, this.b - this.d))));
                }
                this.b = f;
                this.c = f2;
                this.f = f5;
                this.h = f6;
                if (z) {
                    this.d = f3;
                    this.e = f4;
                }
                byte b = 1;
                this.n = true;
                if ((getParent() instanceof ab4) && (this.W != 0 || this.a0 != 0)) {
                    ((ab4) getParent()).invalidate();
                }
                if (!this.x && (fb4Var4 = this.K) != null) {
                    this.x = true;
                    fb4Var4.C();
                }
                if (!this.y && z && (fb4Var3 = this.K) != null) {
                    this.y = true;
                    fb4Var3.g();
                }
                if (this.y && !z && (fb4Var2 = this.K) != null) {
                    this.y = false;
                    fb4Var2.f();
                }
                if (!this.q0 && !this.H && (fb4Var = this.K) != null) {
                    fb4Var.i(this);
                    this.H = true;
                }
                fb4 fb4Var5 = this.K;
                if (fb4Var5 != null) {
                    fb4Var5.B(bxb.x((float) getHeight(), 2.0f, scaleX, this.L.y) < ((float) cn.M(66.0f)));
                    this.K.d(y50.B((float) getHeight(), 2.0f, scaleX, this.L.y) > ((float) (((View) getParent()).getHeight() - cn.M(114.0f))));
                }
                fb4 fb4Var6 = this.K;
                boolean z2 = (fb4Var6 == null || fb4Var6.o()) && !z && hgf.a(f5, f6, ((float) ((View) getParent()).getWidth()) / 2.0f, (float) (((View) getParent()).getHeight() - cn.M(76.0f))) < ((float) cn.M(32.0f));
                if (this.I != z2) {
                    ValueAnimator valueAnimator = this.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.t0 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s0, z2 ? 0.5f : 1.0f);
                    this.t0 = ofFloat;
                    ofFloat.addUpdateListener(new db4(this, b));
                    this.t0.setInterpolator(k93.h);
                    this.t0.setDuration(280L);
                    this.t0.start();
                    this.I = z2;
                    fb4 fb4Var7 = this.K;
                    if (fb4Var7 != null) {
                        fb4Var7.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        fb4 fb4Var;
        fb4 fb4Var2;
        if (this.x) {
            this.K.e(this.I);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.J && !this.n && !this.w && !this.H && (fb4Var2 = this.K) != null) {
            fb4Var2.i(this);
        }
        if (this.n && (fb4Var = this.K) != null) {
            fb4Var.B(false);
            this.K.d(false);
        }
        cn.r(this.N);
        this.J = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.H = false;
        this.R = this.Q;
        l53 l53Var = this.S;
        if (l53Var != null) {
            cn.r(l53Var);
            this.S = null;
        }
        this.d0 = this.W;
        cn.r(this.b0);
        this.e0 = this.a0;
        cn.r(this.c0);
        if (getParent() instanceof ab4) {
            ((ab4) getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof r6a) {
                float f = this.s0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - cn.M(76.0f)) - getY();
                float f2 = this.s0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x012e, code lost:
    
        if (java.lang.Math.abs(((getScaleY() * ((b() / 2.0f) - getStickyPaddingBottom())) + r9.L.y) - (r10.getMeasuredHeight() - cn.M(64.0f))) > cn.M(12.0f)) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2) {
        int i;
        PointF pointF = this.L;
        pointF.x += f;
        pointF.y += f2;
        if (((View) getParent()) != null) {
            int i2 = 3;
            if (!this.h0) {
                if (Math.abs(this.L.x - (r10.getMeasuredWidth() / 2.0f)) > cn.M(12.0f) || this.L.y >= r10.getMeasuredHeight() - cn.M(112.0f)) {
                    if (Math.abs((this.L.x - (getScaleX() * (getStickyPaddingLeft() + (p() / 2.0f)))) - cn.M(8.0f)) <= cn.M(12.0f)) {
                        i = 1;
                    } else {
                        if (Math.abs(((getScaleX() * ((p() / 2.0f) - getStickyPaddingRight())) + this.L.x) - (r10.getMeasuredWidth() - cn.M(8.0f))) <= cn.M(12.0f)) {
                            i = 3;
                        }
                    }
                } else {
                    i = 2;
                }
                if (this.d0 != i) {
                    this.d0 = i;
                    if (i == 0) {
                        n();
                    } else {
                        cn.h3(this.b0, 250L);
                    }
                }
                if (!this.h0) {
                    if (Math.abs(this.L.y - (r10.getMeasuredHeight() / 2.0f)) <= cn.M(12.0f)) {
                        i2 = 2;
                    } else {
                        if (Math.abs((this.L.y - (getScaleY() * (getStickyPaddingTop() + (b() / 2.0f)))) - cn.M(64.0f)) <= cn.M(12.0f)) {
                            i2 = 1;
                        }
                    }
                    if (this.e0 != i2) {
                        this.e0 = i2;
                        if (i2 == 0) {
                            o();
                        } else {
                            cn.h3(this.c0, 250L);
                        }
                    }
                }
                i2 = 0;
                if (this.e0 != i2) {
                }
            }
            i = 0;
            if (this.d0 != i) {
            }
            if (!this.h0) {
            }
            i2 = 0;
            if (this.e0 != i2) {
            }
        }
        k();
    }

    public final void f(float f) {
        byte b = 0;
        if (this.W != 0) {
            this.d0 = 0;
            n();
        }
        if (this.a0 != 0) {
            this.e0 = 0;
            o();
        }
        this.n0 = f;
        if (this.P) {
            if (Math.abs(this.Q - f) >= 12.0f || this.h0) {
                this.R = -1;
                l53 l53Var = this.S;
                if (l53Var != null) {
                    cn.r(l53Var);
                    this.S = null;
                }
                ValueAnimator valueAnimator = this.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                this.V = duration;
                duration.setInterpolator(k93.f);
                this.V.addUpdateListener(new db4(this, b));
                this.V.addListener(new eb4(this, (byte) 3));
                this.V.start();
                this.P = false;
            } else {
                f = this.U != null ? this.T : this.Q;
            }
        } else if (!this.h0) {
            Iterator it = u0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int intValue = ((Integer) it.next()).intValue();
                if (Math.abs(intValue - f) < 4.0f) {
                    if (this.R != intValue) {
                        this.R = intValue;
                        l53 l53Var2 = this.S;
                        if (l53Var2 != null) {
                            cn.r(l53Var2);
                        }
                        l53 l53Var3 = new l53((Object) this, intValue, (byte) 7);
                        this.S = l53Var3;
                        cn.h3(l53Var3, 250L);
                    }
                }
            }
        }
        ValueAnimator valueAnimator3 = this.V;
        if (valueAnimator3 != null) {
            f = cn.d2(0.0f, f, valueAnimator3.getAnimatedFraction());
        }
        g(f);
    }

    public final void g(float f) {
        setRotation(f);
        if (this.W != 0 || this.a0 != 0) {
            k();
        }
        m();
    }

    public float getBounceScale() {
        return 0.04f;
    }

    public float getMaxScale() {
        return 100.0f;
    }

    public float getMinScale() {
        return 0.0f;
    }

    public PointF getPosition() {
        return this.L;
    }

    public float getPositionX() {
        float f;
        float f2 = this.L.x;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.W;
            if (i == 1) {
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + cn.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - cn.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                return cn.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getPositionY() {
        float f;
        float f2 = this.L.y;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.a0;
            if (i == 1) {
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + cn.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - cn.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                return cn.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getScale() {
        return getScaleX();
    }

    public sm9 getSelectionBounds() {
        return new sm9(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public float getStickyPaddingBottom() {
        return 0.0f;
    }

    public float getStickyPaddingLeft() {
        return 0.0f;
    }

    public float getStickyPaddingRight() {
        return 0.0f;
    }

    public float getStickyPaddingTop() {
        return 0.0f;
    }

    public final int getStickyX() {
        return this.W;
    }

    public final int getStickyY() {
        return this.a0;
    }

    public UUID getUUID() {
        return this.O;
    }

    public final void h(float... fArr) {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.f0 = duration;
        duration.setInterpolator(k93.f);
        this.f0.addUpdateListener(new db4(this, (byte) 3));
        this.f0.addListener(new eb4(this, (byte) 0));
        this.f0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.g0 = duration;
        duration.setInterpolator(k93.f);
        this.g0.addUpdateListener(new db4(this, (byte) 4));
        this.g0.addListener(new eb4(this, (byte) 1));
        this.g0.start();
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.q0;
    }

    public final void j(float f) {
        float f2 = this.m0;
        float f3 = f * f2;
        this.m0 = f3;
        float i = Utilities.i(Math.max(f3, 0.1f), getMaxScale(), getMinScale());
        if (!(this instanceof nk9)) {
            if ((i >= getMaxScale() || i <= getMinScale()) != (f2 >= getMaxScale() || f2 <= getMinScale())) {
                try {
                    performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
        setScaleX(i);
        setScaleY(i);
    }

    public void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
    }

    public final void l(FrameLayout frameLayout, boolean z) {
        if (this.q0 != z) {
            this.q0 = z;
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            if (this.M == null) {
                if (!z && frameLayout == null) {
                    return;
                }
                gb4 a = a();
                this.M = a;
                a.f = !this.h0;
                a.invalidate();
                frameLayout.addView(this.M);
                this.o0 = 0.0f;
            }
            this.M.b();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o0, z ? 1.0f : 0.0f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new db4(this, (byte) 2));
            this.p0.addListener(new eb4(this, (byte) 4));
            this.p0.setDuration(280L);
            this.p0.setInterpolator(k93.h);
            this.p0.start();
        }
    }

    public final void m() {
        gb4 gb4Var = this.M;
        if (gb4Var != null) {
            gb4Var.b();
        }
    }

    public final void n() {
        cn.r(this.b0);
        int i = this.W;
        int i2 = this.d0;
        if (i == i2) {
            return;
        }
        this.W = i2;
        if (getParent() instanceof ab4) {
            ((ab4) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.d0 == 0) {
            h(1.0f, 0.0f);
        } else {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            h(0.0f, 1.0f);
        }
    }

    public final void o() {
        cn.r(this.c0);
        int i = this.a0;
        int i2 = this.e0;
        if (i == i2) {
            return;
        }
        this.a0 = i2;
        if (getParent() instanceof ab4) {
            ((ab4) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e0 == 0) {
            i(1.0f, 0.0f);
        } else {
            try {
                performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            i(0.0f, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.K.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked;
        hb4 hb4Var;
        boolean z2;
        if (this.K.p()) {
            fb4 fb4Var = this.K;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float[] fArr = this.j0;
            fb4Var.u(rawX, rawY, fArr);
            boolean z3 = motionEvent.getPointerCount() > 1;
            float[] fArr2 = this.k0;
            if (z3) {
                if (Build.VERSION.SDK_INT < 29) {
                    z = false;
                    float[] fArr3 = this.l0;
                    if (z) {
                        fArr3[0] = fArr[0];
                        fArr3[1] = fArr[1];
                    } else {
                        fArr3[0] = (fArr[0] + fArr2[0]) / 2.0f;
                        fArr3[1] = (fArr[1] + fArr2[1]) / 2.0f;
                    }
                    if (this.h0 != z) {
                        this.b = fArr[0];
                        this.c = fArr[1];
                        this.d = fArr2[0];
                        this.e = fArr2[1];
                        this.f = fArr3[0];
                        this.h = fArr3[1];
                        gb4 gb4Var = this.M;
                        if (gb4Var != null) {
                            gb4Var.f = !z;
                            gb4Var.invalidate();
                        }
                    }
                    this.h0 = z;
                    float f = fArr3[0];
                    float f2 = fArr3[1];
                    actionMasked = motionEvent.getActionMasked();
                    t71 t71Var = this.a;
                    if (actionMasked == 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                hb4Var = this;
                                z2 = hb4Var.c(fArr[0], fArr[1], fArr2[0], fArr2[1], z);
                            } else if (actionMasked != 3) {
                                hb4Var = this;
                                z2 = false;
                            }
                            hb4Var.i0 = z;
                            if (!super.onTouchEvent(motionEvent) || z2) {
                                return true;
                            }
                        }
                        hb4Var = this;
                        hb4Var.d(actionMasked == 3);
                        t71Var.c(false);
                        gb4 gb4Var2 = hb4Var.M;
                        if (gb4Var2 != null) {
                            gb4Var2.f = true;
                            gb4Var2.invalidate();
                        }
                    } else {
                        hb4Var = this;
                        hb4Var.i0 = false;
                        hb4Var.b = fArr[0];
                        hb4Var.c = fArr[1];
                        hb4Var.f = f;
                        hb4Var.h = f2;
                        hb4Var.r = false;
                        hb4Var.s = true;
                        if ((hb4Var.getParent() instanceof ab4) && (hb4Var.W != 0 || hb4Var.a0 != 0)) {
                            ((ab4) hb4Var.getParent()).invalidate();
                        }
                        t71Var.c(true);
                        cb4 cb4Var = hb4Var.N;
                        cn.r(cb4Var);
                        if (!z) {
                            cn.h3(cb4Var, ViewConfiguration.getLongPressTimeout());
                        }
                    }
                    z2 = true;
                    hb4Var.i0 = z;
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                    return true;
                }
                this.K.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr2);
            }
            z = z3;
            float[] fArr32 = this.l0;
            if (z) {
            }
            if (this.h0 != z) {
            }
            this.h0 = z;
            float f3 = fArr32[0];
            float f22 = fArr32[1];
            actionMasked = motionEvent.getActionMasked();
            t71 t71Var2 = this.a;
            if (actionMasked == 0) {
            }
            z2 = true;
            hb4Var.i0 = z;
            if (!super.onTouchEvent(motionEvent)) {
            }
            return true;
        }
        return false;
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(fb4 fb4Var) {
        this.K = fb4Var;
    }

    public void setPosition(PointF pointF) {
        this.L = pointF;
        k();
    }

    public void setScale(float f) {
        this.m0 = f;
        setScaleX(f);
        setScaleY(f);
    }

    public void setSelectionVisibility(boolean z) {
        gb4 gb4Var = this.M;
        if (gb4Var == null) {
            return;
        }
        gb4Var.setVisibility(z ? 0 : 8);
    }

    public void setStickyX(int i) {
        this.d0 = i;
        this.W = i;
    }

    public void setStickyY(int i) {
        this.e0 = i;
        this.a0 = i;
    }

    public void setIsVideo(boolean z) {
    }
}
