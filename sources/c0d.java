// default package

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class c0d extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public jxa K;
    public float L;
    public float M;
    public float N;
    public float O;
    public jxa P;
    public float Q;
    public float R;
    public long S;
    public boolean T;
    public float U;
    public float V;
    public long W;
    public final int a;
    public boolean a0;
    public final short b;
    public final yzc b0;
    public View c;
    public float c0;
    public b0d d;
    public Runnable d0;
    public a0d e;
    public float e0;
    public ew4 f;
    public double f0;
    public long g0;
    public g99 h;
    public float h0;
    public float i0;
    public float j0;
    public final yzc k0;
    public int l0;
    public final zzc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [yzc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [yzc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c0d(int i, Context context, boolean z) {
        super(context);
        ew4 ew4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: yzc
            public final /* synthetic */ c0d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                c0d c0dVar = this.b;
                switch (b2) {
                    case 0:
                        if (c0dVar.n) {
                            float min = c0dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            c0dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = c0dVar.U;
                            float f2 = c0dVar.V;
                            c0dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            c0dVar.V = f2 * exp;
                            c0dVar.k();
                            if (Math.abs(c0dVar.V) <= 0.5f) {
                                c0dVar.V = 0.0f;
                                c0dVar.a0 = false;
                                c0dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(c0dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (c0dVar.r && c0dVar.y && c0dVar.f != null) {
                            float min2 = c0dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            c0dVar.g0 = j;
                            if (c0dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = c0dVar.H;
                                float f4 = c0dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = c0dVar.e0;
                                c0dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                c0dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + c0dVar.f0) % 6.283185307179586d;
                                c0dVar.f0 = d;
                                c0dVar.I = ((float) Math.sin(d)) * 9.0f;
                                c0dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(c0dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: yzc
            public final /* synthetic */ c0d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                c0d c0dVar = this.b;
                switch (b22) {
                    case 0:
                        if (c0dVar.n) {
                            float min = c0dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            c0dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = c0dVar.U;
                            float f2 = c0dVar.V;
                            c0dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            c0dVar.V = f2 * exp;
                            c0dVar.k();
                            if (Math.abs(c0dVar.V) <= 0.5f) {
                                c0dVar.V = 0.0f;
                                c0dVar.a0 = false;
                                c0dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(c0dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (c0dVar.r && c0dVar.y && c0dVar.f != null) {
                            float min2 = c0dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            c0dVar.g0 = j;
                            if (c0dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = c0dVar.H;
                                float f4 = c0dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = c0dVar.e0;
                                c0dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                c0dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + c0dVar.f0) % 6.283185307179586d;
                                c0dVar.f0 = d;
                                c0dVar.I = ((float) Math.sin(d)) * 9.0f;
                                c0dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(c0dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new zzc(this, b);
        int M = ul.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && fma.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    a0d a0dVar = new a0d(this, context);
                    this.e = a0dVar;
                    ew4 ew4Var2 = a0dVar.b;
                    this.f = ew4Var2;
                    ew4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    b0d b0dVar = new b0d(this, context);
                    this.d = b0dVar;
                    this.f = b0dVar.a;
                    this.c = b0dVar;
                }
                ew4Var = this.f;
                if (ew4Var != null) {
                    ew4Var.z = svb.Uk;
                    ew4Var.A = svb.Vk;
                    ew4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        ew4Var = this.f;
        if (ew4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setIdleAnimationEnabled(z);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setPaused(z);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            jxa jxaVar = new jxa(new ao4(this.c.getScaleX()));
            this.K = jxaVar;
            kxa kxaVar = new kxa(f);
            kxaVar.a(0.55f);
            kxaVar.b(280.0f);
            jxaVar.m = kxaVar;
            this.K.f(0.001f);
            this.K.b(new xzc(this, (byte) 0));
            this.K.a(new lx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        ew4 ew4Var = this.f;
        if (ew4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        ew4Var.d = xg4.A(1.0f, f3, f2, f);
        ew4Var.i = xg4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(c0d c0dVar) {
        ew4 ew4Var;
        if (c0dVar == null || (ew4Var = c0dVar.f) == null || this.f == null) {
            return;
        }
        this.H = ew4Var.d;
        this.I = ew4Var.i;
        b();
    }

    public final void d() {
        g99 g99Var = new g99(getContext());
        this.h = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        g99 g99Var2 = this.h;
        short s = this.b;
        g99Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new mya(this, (byte) 27));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (this.f != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(r0.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(n63.h);
                    this.J.addUpdateListener(new dxb(this, (byte) 21));
                    this.J.addListener(new xwc(this, (byte) 4));
                    this.J.start();
                } else {
                    this.j0 = 1.0f;
                    this.i0 = 0.0f;
                    this.h0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.J) != null) {
            valueAnimator.removeAllListeners();
            this.J.cancel();
            this.J = null;
            this.j0 = 1.0f;
            this.i0 = 0.0f;
            this.h0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            jxa jxaVar = this.K;
            if (jxaVar != null) {
                jxaVar.d();
                this.K = null;
            }
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            if (this.f != null) {
                setRenderScale(1.0f);
            }
        }
    }

    public final /* synthetic */ void f(boolean z, float f) {
        if (z || f > 1.001f || this.f == null) {
            return;
        }
        setRenderScale(1.0f);
    }

    public final void g() {
        this.y = true;
        setClipChildren(false);
        setClipToPadding(false);
        removeCallbacks(this.m0);
        setClickable(false);
        if (this.f != null) {
            b0d b0dVar = this.d;
            if (b0dVar != null) {
                b0dVar.K = 3.5f;
                b0dVar.a.h = b0dVar.J / 3.5f;
                b0dVar.f();
            }
            setIdleAnimationEnabled(false);
            ew4 ew4Var = this.f;
            this.H = ew4Var.d;
            this.I = ew4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                yzc yzcVar = this.k0;
                choreographer.removeFrameCallback(yzcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(yzcVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        if (this.f == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(r2.i + r2.j);
    }

    public float getFlightYaw() {
        if (this.f == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(r2.d + r2.f);
    }

    public final void h() {
        if (this.f != null) {
            e(false);
            this.l0++;
            removeCallbacks(this.m0);
            Choreographer.getInstance().removeFrameCallback(this.k0);
            this.g0 = 0L;
            this.e0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            b0d b0dVar = this.d;
            if (b0dVar != null) {
                b0dVar.setPaused(true);
                b0dVar.onPause();
            }
            a0d a0dVar = this.e;
            if (a0dVar != null) {
                a0dVar.o();
            }
            removeView(this.c);
            this.d = null;
            this.e = null;
            this.f = null;
            d();
            View view = this.c;
            int i = this.a;
            addView(view, new FrameLayout.LayoutParams(i, i, 17));
            this.r = false;
            if (this.c0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.d0;
            this.d0 = null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i() {
        if (this.f == null || !this.r || this.y) {
            return;
        }
        setIdleAnimationEnabled(true);
    }

    public final void j() {
        boolean z = !this.s && this.n && isShown() && getWindowVisibility() == 0 && hasWindowFocus();
        if (this.r != z) {
            this.r = z;
            if (!z) {
                e(false);
            }
            int i = this.l0 + 1;
            this.l0 = i;
            if (this.f == null) {
                g99 g99Var = this.h;
                if (g99Var != null) {
                    if (!z) {
                        this.x = g99Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            g99Var.d();
                        }
                        this.w = true;
                        return;
                    }
                }
                return;
            }
            removeCallbacks(this.m0);
            setIdleAnimationEnabled(false);
            if (this.y) {
                yzc yzcVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(yzcVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(yzcVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(yzcVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                ew4 ew4Var = this.f;
                ew4Var.d = 0.0f;
                ew4Var.i = 0.0f;
                m(new lqc(this, i, (byte) 4));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.f = this.U + this.M;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new zzc(this, (byte) 1));
        } else if (runnable != null) {
            post(new zzc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.w = runnable;
            if (b0dVar.s && runnable != null) {
                b0dVar.w = null;
                runnable.run();
            }
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.b0 = runnable;
            if (!a0dVar.a0 || runnable == null) {
                return;
            }
            a0dVar.b0 = null;
            runnable.run();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.n = false;
        Choreographer.getInstance().removeFrameCallback(this.b0);
        jxa jxaVar = this.P;
        if (jxaVar != null) {
            jxaVar.d();
            this.P = null;
            setTranslationX(0.0f);
        }
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = 0L;
        this.a0 = false;
        this.T = false;
        this.W = 0L;
        this.V = 0.0f;
        this.U = 0.0f;
        k();
        j();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (isEnabled() && this.y && this.f != null && this.r) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft();
        int i3 = this.a;
        int resolveSize = View.resolveSize(getPaddingRight() + paddingLeft + i3, i);
        int resolveSize2 = View.resolveSize(getPaddingBottom() + getPaddingTop() + i3, i2);
        setMeasuredDimension(resolveSize, resolveSize2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.min((resolveSize - getPaddingLeft()) - getPaddingRight(), (resolveSize2 - getPaddingTop()) - getPaddingBottom())), TLObject.FLAG_30);
        this.c.measure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !this.y || this.f == null || !this.r) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
                this.J = null;
            }
            this.e0 = 0.0f;
            this.E = motionEvent.getPointerId(0);
            this.F = motionEvent.getX();
            this.G = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a(3.0f);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.E);
                if (findPointerIndex < 0) {
                    e(true);
                    return true;
                }
                float f = 0.8f / ul.p;
                ew4 ew4Var = this.f;
                ew4Var.d = xg4.A(motionEvent.getX(findPointerIndex), this.F, f, ew4Var.d);
                ew4 ew4Var2 = this.f;
                ew4Var2.i = xg4.A(motionEvent.getY(findPointerIndex), this.G, f, ew4Var2.i);
                this.F = motionEvent.getX(findPointerIndex);
                this.G = motionEvent.getY(findPointerIndex);
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    if (this.E == -1) {
                        return false;
                    }
                } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.E) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.E = motionEvent.getPointerId(i);
                    this.F = motionEvent.getX(i);
                    this.G = motionEvent.getY(i);
                }
                return true;
            }
        }
        e(true);
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        j();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        j();
    }

    public void setContinuousRotation(float f) {
        this.c0 = f;
        g();
        setEnabled(false);
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.g = f + this.N;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotation(f + this.N);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        e(false);
    }

    public void setHeaderTilt(float f) {
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.j = f;
        }
    }

    public void setIntroProgress(float f) {
        float f2 = 1.0f - f;
        float f3 = (2.0f * f2) + 1.0f;
        this.c.setScaleX(f3);
        this.c.setScaleY(f3);
        if (this.f != null) {
            setRenderScale(f3 > 1.0f ? 3.5f : 1.0f);
        }
        this.M = f2 * (-720.0f);
        this.N = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.g = this.L + this.N;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(t2b t2bVar) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setStarParticlesView(t2bVar);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setStarParticlesView(t2bVar);
        }
    }
}
