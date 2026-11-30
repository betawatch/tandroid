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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class q44 extends FrameLayout {
    public static final List r0 = Arrays.asList(-90, 0, 90, Integer.valueOf(ep7.J2));
    public boolean E;
    public boolean F;
    public boolean G;
    public o44 H;
    public PointF I;
    public p44 J;
    public final l44 K;
    public final UUID L;
    public boolean M;
    public int N;
    public int O;
    public rl3 P;
    public float Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public int T;
    public int U;
    public final l44 V;
    public final l44 W;
    public final w41 a;
    public int a0;
    public float b;
    public int b0;
    public float c;
    public ValueAnimator c0;
    public float d;
    public ValueAnimator d0;
    public float e;
    public boolean e0;
    public float f;
    public boolean f0;
    public final float[] g0;
    public float h;
    public final float[] h0;
    public final float[] i0;
    public float j0;
    public float k0;
    public float l0;
    public ValueAnimator m0;
    public boolean n;
    public boolean n0;
    public FrameLayout o0;
    public float p0;
    public ValueAnimator q0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v0, types: [l44] */
    /* JADX WARN: Type inference failed for: r0v2, types: [l44] */
    /* JADX WARN: Type inference failed for: r1v1, types: [l44] */
    public q44(Context context, PointF pointF) {
        super(context);
        this.a = new w41(this);
        final byte b = 0;
        this.n = false;
        this.r = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.K = new Runnable(this) { // from class: l44
            public final /* synthetic */ q44 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                q44 q44Var = this.b;
                switch (b2) {
                    case 0:
                        q44Var.G = true;
                        if (q44Var.H != null) {
                            try {
                                q44Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            q44Var.H.A(q44Var);
                            break;
                        }
                        break;
                    case 1:
                        q44Var.n();
                        break;
                    default:
                        q44Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.M = true;
        this.N = 0;
        this.O = -1;
        this.T = 0;
        this.U = 0;
        this.V = new Runnable(this) { // from class: l44
            public final /* synthetic */ q44 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                q44 q44Var = this.b;
                switch (b22) {
                    case 0:
                        q44Var.G = true;
                        if (q44Var.H != null) {
                            try {
                                q44Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            q44Var.H.A(q44Var);
                            break;
                        }
                        break;
                    case 1:
                        q44Var.n();
                        break;
                    default:
                        q44Var.o();
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.W = new Runnable(this) { // from class: l44
            public final /* synthetic */ q44 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                q44 q44Var = this.b;
                switch (b22) {
                    case 0:
                        q44Var.G = true;
                        if (q44Var.H != null) {
                            try {
                                q44Var.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                            q44Var.H.A(q44Var);
                            break;
                        }
                        break;
                    case 1:
                        q44Var.n();
                        break;
                    default:
                        q44Var.o();
                        break;
                }
            }
        };
        this.g0 = new float[2];
        this.h0 = new float[2];
        this.i0 = new float[2];
        this.j0 = 1.0f;
        this.n0 = false;
        this.p0 = 1.0f;
        this.L = UUID.randomUUID();
        this.I = pointF;
    }

    public p44 a() {
        z59 z59Var = new z59(this, getContext(), (byte) 0);
        z59Var.r = new RectF();
        return z59Var;
    }

    public final float b() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()));
    }

    public final boolean c(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        o44 o44Var;
        o44 o44Var2;
        o44 o44Var3;
        o44 o44Var4;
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
                gl.r(this.K);
                e(f7, f8);
                if (z) {
                    float a = awe.a(f, f2, f3, f4);
                    float a2 = awe.a(this.b, this.c, this.d, this.e);
                    if (a2 > 0.0f) {
                        j(a / a2);
                    }
                    f(this.k0 + ((float) Math.toDegrees(Math.atan2(f2 - f4, f - f3) - Math.atan2(this.c - this.e, this.b - this.d))));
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
                if ((getParent() instanceof j44) && (this.T != 0 || this.U != 0)) {
                    ((j44) getParent()).invalidate();
                }
                if (!this.x && (o44Var4 = this.H) != null) {
                    this.x = true;
                    o44Var4.C();
                }
                if (!this.y && z && (o44Var3 = this.H) != null) {
                    this.y = true;
                    o44Var3.g();
                }
                if (this.y && !z && (o44Var2 = this.H) != null) {
                    this.y = false;
                    o44Var2.f();
                }
                if (!this.n0 && !this.E && (o44Var = this.H) != null) {
                    o44Var.i(this);
                    this.E = true;
                }
                o44 o44Var5 = this.H;
                if (o44Var5 != null) {
                    o44Var5.B(ck9.x((float) getHeight(), 2.0f, scaleX, this.I.y) < ((float) gl.M(66.0f)));
                    this.H.d(b00.B((float) getHeight(), 2.0f, scaleX, this.I.y) > ((float) (((View) getParent()).getHeight() - gl.M(114.0f))));
                }
                o44 o44Var6 = this.H;
                boolean z2 = (o44Var6 == null || o44Var6.o()) && !z && awe.a(f5, f6, ((float) ((View) getParent()).getWidth()) / 2.0f, (float) (((View) getParent()).getHeight() - gl.M(76.0f))) < ((float) gl.M(32.0f));
                if (this.F != z2) {
                    ValueAnimator valueAnimator = this.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.q0 = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.p0, z2 ? 0.5f : 1.0f);
                    this.q0 = ofFloat;
                    ofFloat.addUpdateListener(new m44(this, b));
                    this.q0.setInterpolator(t43.h);
                    this.q0.setDuration(280L);
                    this.q0.start();
                    this.F = z2;
                    o44 o44Var7 = this.H;
                    if (o44Var7 != null) {
                        o44Var7.j(z2);
                    }
                }
                this.a.c(false);
                return true;
            }
        }
        return false;
    }

    public final void d(boolean z) {
        o44 o44Var;
        o44 o44Var2;
        if (this.x) {
            this.H.e(this.F);
            this.x = false;
        }
        this.y = false;
        if (!z && !this.G && !this.n && !this.w && !this.E && (o44Var2 = this.H) != null) {
            o44Var2.i(this);
        }
        if (this.n && (o44Var = this.H) != null) {
            o44Var.B(false);
            this.H.d(false);
        }
        gl.r(this.K);
        this.G = false;
        this.n = false;
        this.w = false;
        this.r = true;
        this.s = false;
        this.E = false;
        this.O = this.N;
        rl3 rl3Var = this.P;
        if (rl3Var != null) {
            gl.r(rl3Var);
            this.P = null;
        }
        this.a0 = this.T;
        gl.r(this.V);
        this.b0 = this.U;
        gl.r(this.W);
        if (getParent() instanceof j44) {
            ((j44) getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float a = this.a.a(getBounceScale());
        canvas.save();
        canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
        if (getParent() instanceof View) {
            View view = (View) getParent();
            if (this instanceof zr9) {
                float f = this.p0;
                canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            } else {
                float width = (view.getWidth() / 2.0f) - getX();
                float height = (view.getHeight() - gl.M(76.0f)) - getY();
                float f2 = this.p0;
                canvas.scale(f2, f2, width, height);
            }
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x012e, code lost:
    
        if (java.lang.Math.abs(((getScaleY() * ((b() / 2.0f) - getStickyPaddingBottom())) + r9.I.y) - (r10.getMeasuredHeight() - gl.M(64.0f))) > gl.M(12.0f)) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2) {
        int i;
        PointF pointF = this.I;
        pointF.x += f;
        pointF.y += f2;
        if (((View) getParent()) != null) {
            int i2 = 3;
            if (!this.e0) {
                if (Math.abs(this.I.x - (r10.getMeasuredWidth() / 2.0f)) > gl.M(12.0f) || this.I.y >= r10.getMeasuredHeight() - gl.M(112.0f)) {
                    if (Math.abs((this.I.x - (getScaleX() * (getStickyPaddingLeft() + (p() / 2.0f)))) - gl.M(8.0f)) <= gl.M(12.0f)) {
                        i = 1;
                    } else {
                        if (Math.abs(((getScaleX() * ((p() / 2.0f) - getStickyPaddingRight())) + this.I.x) - (r10.getMeasuredWidth() - gl.M(8.0f))) <= gl.M(12.0f)) {
                            i = 3;
                        }
                    }
                } else {
                    i = 2;
                }
                if (this.a0 != i) {
                    this.a0 = i;
                    if (i == 0) {
                        n();
                    } else {
                        gl.e3(this.V, 250L);
                    }
                }
                if (!this.e0) {
                    if (Math.abs(this.I.y - (r10.getMeasuredHeight() / 2.0f)) <= gl.M(12.0f)) {
                        i2 = 2;
                    } else {
                        if (Math.abs((this.I.y - (getScaleY() * (getStickyPaddingTop() + (b() / 2.0f)))) - gl.M(64.0f)) <= gl.M(12.0f)) {
                            i2 = 1;
                        }
                    }
                    if (this.b0 != i2) {
                        this.b0 = i2;
                        if (i2 == 0) {
                            o();
                        } else {
                            gl.e3(this.W, 250L);
                        }
                    }
                }
                i2 = 0;
                if (this.b0 != i2) {
                }
            }
            i = 0;
            if (this.a0 != i) {
            }
            if (!this.e0) {
            }
            i2 = 0;
            if (this.b0 != i2) {
            }
        }
        k();
    }

    public final void f(float f) {
        byte b = 0;
        if (this.T != 0) {
            this.a0 = 0;
            n();
        }
        if (this.U != 0) {
            this.b0 = 0;
            o();
        }
        this.k0 = f;
        if (this.M) {
            if (Math.abs(this.N - f) >= 12.0f || this.e0) {
                this.O = -1;
                rl3 rl3Var = this.P;
                if (rl3Var != null) {
                    gl.r(rl3Var);
                    this.P = null;
                }
                ValueAnimator valueAnimator = this.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                this.S = duration;
                duration.setInterpolator(t43.f);
                this.S.addUpdateListener(new m44(this, b));
                this.S.addListener(new n44(this, (byte) 3));
                this.S.start();
                this.M = false;
            } else {
                f = this.R != null ? this.Q : this.N;
            }
        } else if (!this.e0) {
            Iterator it = r0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int intValue = ((Integer) it.next()).intValue();
                if (Math.abs(intValue - f) < 4.0f) {
                    if (this.O != intValue) {
                        this.O = intValue;
                        rl3 rl3Var2 = this.P;
                        if (rl3Var2 != null) {
                            gl.r(rl3Var2);
                        }
                        rl3 rl3Var3 = new rl3((Object) this, intValue, (byte) 5);
                        this.P = rl3Var3;
                        gl.e3(rl3Var3, 250L);
                    }
                }
            }
        }
        ValueAnimator valueAnimator3 = this.S;
        if (valueAnimator3 != null) {
            f = gl.a2(0.0f, f, valueAnimator3.getAnimatedFraction());
        }
        g(f);
    }

    public final void g(float f) {
        setRotation(f);
        if (this.T != 0 || this.U != 0) {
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
        return this.I;
    }

    public float getPositionX() {
        float f;
        float f2 = this.I.x;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.T;
            if (i == 1) {
                f = (getScaleX() * ((p() / 2.0f) - getStickyPaddingLeft())) + gl.M(8.0f);
            } else if (i == 2) {
                f = view.getMeasuredWidth() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredWidth() - gl.M(8.0f)) - (getScaleX() * (getStickyPaddingRight() + (p() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                return gl.S1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            if (f != 0.0f) {
                return f;
            }
        }
        return f2;
    }

    public float getPositionY() {
        float f;
        float f2 = this.I.y;
        if (getParent() != null) {
            View view = (View) getParent();
            int i = this.U;
            if (i == 1) {
                f = (getScaleY() * ((b() / 2.0f) - getStickyPaddingTop())) + gl.M(64.0f);
            } else if (i == 2) {
                f = view.getMeasuredHeight() / 2.0f;
            } else if (i == 3) {
                f = (view.getMeasuredHeight() - gl.M(64.0f)) - (getScaleY() * (getStickyPaddingBottom() + (b() / 2.0f)));
            } else {
                f = f2;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                return gl.S1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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

    public i89 getSelectionBounds() {
        return new i89(0.0f, 0.0f, 0.0f, 0.0f);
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
        return this.T;
    }

    public final int getStickyY() {
        return this.U;
    }

    public UUID getUUID() {
        return this.L;
    }

    public final void h(float... fArr) {
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.c0 = duration;
        duration.setInterpolator(t43.f);
        this.c0.addUpdateListener(new m44(this, (byte) 3));
        this.c0.addListener(new n44(this, (byte) 0));
        this.c0.start();
    }

    public final void i(float... fArr) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(fArr).setDuration(150L);
        this.d0 = duration;
        duration.setInterpolator(t43.f);
        this.d0.addUpdateListener(new m44(this, (byte) 4));
        this.d0.addListener(new n44(this, (byte) 1));
        this.d0.start();
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.n0;
    }

    public final void j(float f) {
        float f2 = this.j0;
        float f3 = f * f2;
        this.j0 = f3;
        float i = Utilities.i(Math.max(f3, 0.1f), getMaxScale(), getMinScale());
        if (!(this instanceof a69)) {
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
        if (this.n0 != z) {
            this.n0 = z;
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.m0 = null;
            }
            if (this.J == null) {
                if (!z && frameLayout == null) {
                    return;
                }
                p44 a = a();
                this.J = a;
                a.f = !this.e0;
                a.invalidate();
                frameLayout.addView(this.J);
                this.l0 = 0.0f;
            }
            this.J.b();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l0, z ? 1.0f : 0.0f);
            this.m0 = ofFloat;
            ofFloat.addUpdateListener(new m44(this, (byte) 2));
            this.m0.addListener(new n44(this, (byte) 4));
            this.m0.setDuration(280L);
            this.m0.setInterpolator(t43.h);
            this.m0.start();
        }
    }

    public final void m() {
        p44 p44Var = this.J;
        if (p44Var != null) {
            p44Var.b();
        }
    }

    public final void n() {
        gl.r(this.V);
        int i = this.T;
        int i2 = this.a0;
        if (i == i2) {
            return;
        }
        this.T = i2;
        if (getParent() instanceof j44) {
            ((j44) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.a0 == 0) {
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
        gl.r(this.W);
        int i = this.U;
        int i2 = this.b0;
        if (i == i2) {
            return;
        }
        this.U = i2;
        if (getParent() instanceof j44) {
            ((j44) getParent()).invalidate();
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.b0 == 0) {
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
        return this.H.p();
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
        q44 q44Var;
        boolean z2;
        if (this.H.p()) {
            o44 o44Var = this.H;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float[] fArr = this.g0;
            o44Var.u(rawX, rawY, fArr);
            boolean z3 = motionEvent.getPointerCount() > 1;
            float[] fArr2 = this.h0;
            if (z3) {
                if (Build.VERSION.SDK_INT < 29) {
                    z = false;
                    float[] fArr3 = this.i0;
                    if (z) {
                        fArr3[0] = fArr[0];
                        fArr3[1] = fArr[1];
                    } else {
                        fArr3[0] = (fArr[0] + fArr2[0]) / 2.0f;
                        fArr3[1] = (fArr[1] + fArr2[1]) / 2.0f;
                    }
                    if (this.e0 != z) {
                        this.b = fArr[0];
                        this.c = fArr[1];
                        this.d = fArr2[0];
                        this.e = fArr2[1];
                        this.f = fArr3[0];
                        this.h = fArr3[1];
                        p44 p44Var = this.J;
                        if (p44Var != null) {
                            p44Var.f = !z;
                            p44Var.invalidate();
                        }
                    }
                    this.e0 = z;
                    float f = fArr3[0];
                    float f2 = fArr3[1];
                    actionMasked = motionEvent.getActionMasked();
                    w41 w41Var = this.a;
                    if (actionMasked == 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                q44Var = this;
                                z2 = q44Var.c(fArr[0], fArr[1], fArr2[0], fArr2[1], z);
                            } else if (actionMasked != 3) {
                                q44Var = this;
                                z2 = false;
                            }
                            q44Var.f0 = z;
                            if (!super.onTouchEvent(motionEvent) || z2) {
                                return true;
                            }
                        }
                        q44Var = this;
                        q44Var.d(actionMasked == 3);
                        w41Var.c(false);
                        p44 p44Var2 = q44Var.J;
                        if (p44Var2 != null) {
                            p44Var2.f = true;
                            p44Var2.invalidate();
                        }
                    } else {
                        q44Var = this;
                        q44Var.f0 = false;
                        q44Var.b = fArr[0];
                        q44Var.c = fArr[1];
                        q44Var.f = f;
                        q44Var.h = f2;
                        q44Var.r = false;
                        q44Var.s = true;
                        if ((q44Var.getParent() instanceof j44) && (q44Var.T != 0 || q44Var.U != 0)) {
                            ((j44) q44Var.getParent()).invalidate();
                        }
                        w41Var.c(true);
                        l44 l44Var = q44Var.K;
                        gl.r(l44Var);
                        if (!z) {
                            gl.e3(l44Var, ViewConfiguration.getLongPressTimeout());
                        }
                    }
                    z2 = true;
                    q44Var.f0 = z;
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                    return true;
                }
                this.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr2);
            }
            z = z3;
            float[] fArr32 = this.i0;
            if (z) {
            }
            if (this.e0 != z) {
            }
            this.e0 = z;
            float f3 = fArr32[0];
            float f22 = fArr32[1];
            actionMasked = motionEvent.getActionMasked();
            w41 w41Var2 = this.a;
            if (actionMasked == 0) {
            }
            z2 = true;
            q44Var.f0 = z;
            if (!super.onTouchEvent(motionEvent)) {
            }
            return true;
        }
        return false;
    }

    public final float p() {
        return (float) ((Math.abs(Math.sin((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredHeight()) + (Math.abs(Math.cos((getRotation() / 180.0f) * 3.141592653589793d)) * getMeasuredWidth()));
    }

    public void setDelegate(o44 o44Var) {
        this.H = o44Var;
    }

    public void setPosition(PointF pointF) {
        this.I = pointF;
        k();
    }

    public void setScale(float f) {
        this.j0 = f;
        setScaleX(f);
        setScaleY(f);
    }

    public void setSelectionVisibility(boolean z) {
        p44 p44Var = this.J;
        if (p44Var == null) {
            return;
        }
        p44Var.setVisibility(z ? 0 : 8);
    }

    public void setStickyX(int i) {
        this.a0 = i;
        this.T = i;
    }

    public void setStickyY(int i) {
        this.b0 = i;
        this.U = i;
    }

    public void setIsVideo(boolean z) {
    }
}
