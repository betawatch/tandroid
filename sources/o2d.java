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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class o2d extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public mza K;
    public float L;
    public float M;
    public float N;
    public float O;
    public mza P;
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
    public final j2d b0;
    public View c;
    public float c0;
    public n2d d;
    public Runnable d0;
    public m2d e;
    public float e0;
    public ww4 f;
    public double f0;
    public long g0;
    public gb9 h;
    public float h0;
    public float i0;
    public float j0;
    public final j2d k0;
    public int l0;
    public final k2d m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [j2d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [j2d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o2d(int i, Context context, boolean z) {
        super(context);
        ww4 ww4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: j2d
            public final /* synthetic */ o2d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                o2d o2dVar = this.b;
                switch (b2) {
                    case 0:
                        if (o2dVar.n) {
                            float min = o2dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            o2dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = o2dVar.U;
                            float f2 = o2dVar.V;
                            o2dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            o2dVar.V = f2 * exp;
                            o2dVar.k();
                            if (Math.abs(o2dVar.V) <= 0.5f) {
                                o2dVar.V = 0.0f;
                                o2dVar.a0 = false;
                                o2dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(o2dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (o2dVar.r && o2dVar.y && o2dVar.f != null) {
                            float min2 = o2dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            o2dVar.g0 = j;
                            if (o2dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = o2dVar.H;
                                float f4 = o2dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = o2dVar.e0;
                                o2dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                o2dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + o2dVar.f0) % 6.283185307179586d;
                                o2dVar.f0 = d;
                                o2dVar.I = ((float) Math.sin(d)) * 9.0f;
                                o2dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(o2dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: j2d
            public final /* synthetic */ o2d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                o2d o2dVar = this.b;
                switch (b22) {
                    case 0:
                        if (o2dVar.n) {
                            float min = o2dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            o2dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = o2dVar.U;
                            float f2 = o2dVar.V;
                            o2dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            o2dVar.V = f2 * exp;
                            o2dVar.k();
                            if (Math.abs(o2dVar.V) <= 0.5f) {
                                o2dVar.V = 0.0f;
                                o2dVar.a0 = false;
                                o2dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(o2dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (o2dVar.r && o2dVar.y && o2dVar.f != null) {
                            float min2 = o2dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            o2dVar.g0 = j;
                            if (o2dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = o2dVar.H;
                                float f4 = o2dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = o2dVar.e0;
                                o2dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                o2dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + o2dVar.f0) % 6.283185307179586d;
                                o2dVar.f0 = d;
                                o2dVar.I = ((float) Math.sin(d)) * 9.0f;
                                o2dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(o2dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new k2d(this, (byte) 0);
        int M = bm.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && goa.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    m2d m2dVar = new m2d(this, context);
                    this.e = m2dVar;
                    ww4 ww4Var2 = m2dVar.b;
                    this.f = ww4Var2;
                    ww4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    n2d n2dVar = new n2d(this, context);
                    this.d = n2dVar;
                    this.f = n2dVar.a;
                    this.c = n2dVar;
                }
                ww4Var = this.f;
                if (ww4Var != null) {
                    ww4Var.z = cyb.Ok;
                    ww4Var.A = cyb.Pk;
                    ww4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        ww4Var = this.f;
        if (ww4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        n2d n2dVar = this.d;
        if (n2dVar != null) {
            n2dVar.setIdleAnimationEnabled(z);
        }
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        n2d n2dVar = this.d;
        if (n2dVar != null) {
            n2dVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        n2d n2dVar = this.d;
        if (n2dVar != null) {
            n2dVar.setPaused(z);
        }
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            mza mzaVar = new mza(new uo4(this.c.getScaleX()));
            this.K = mzaVar;
            nza nzaVar = new nza(f);
            nzaVar.a(0.55f);
            nzaVar.b(280.0f);
            mzaVar.m = nzaVar;
            this.K.f(0.001f);
            this.K.b(new i2d(this, (byte) 0));
            this.K.a(new qx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        ww4 ww4Var = this.f;
        if (ww4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        ww4Var.d = io4.z(1.0f, f3, f2, f);
        ww4Var.i = io4.z(1.0f, f3, this.i0, this.I);
    }

    public final void c(o2d o2dVar) {
        ww4 ww4Var;
        if (o2dVar == null || (ww4Var = o2dVar.f) == null || this.f == null) {
            return;
        }
        this.H = ww4Var.d;
        this.I = ww4Var.i;
        b();
    }

    public final void d() {
        gb9 gb9Var = new gb9(getContext());
        this.h = gb9Var;
        gb9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gb9 gb9Var2 = this.h;
        short s = this.b;
        gb9Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new l2d(this, (byte) 0));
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
                    this.J.setInterpolator(f73.h);
                    this.J.addUpdateListener(new tjb(this, (byte) 26));
                    this.J.addListener(new zwc(this, (byte) 7));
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
            mza mzaVar = this.K;
            if (mzaVar != null) {
                mzaVar.d();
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
            n2d n2dVar = this.d;
            if (n2dVar != null) {
                n2dVar.K = 3.5f;
                n2dVar.a.h = n2dVar.J / 3.5f;
                n2dVar.f();
            }
            setIdleAnimationEnabled(false);
            ww4 ww4Var = this.f;
            this.H = ww4Var.d;
            this.I = ww4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                j2d j2dVar = this.k0;
                choreographer.removeFrameCallback(j2dVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(j2dVar);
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
            n2d n2dVar = this.d;
            if (n2dVar != null) {
                n2dVar.setPaused(true);
                n2dVar.onPause();
            }
            m2d m2dVar = this.e;
            if (m2dVar != null) {
                m2dVar.o();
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
                gb9 gb9Var = this.h;
                if (gb9Var != null) {
                    if (!z) {
                        this.x = gb9Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            gb9Var.d();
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
                j2d j2dVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(j2dVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(j2dVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(j2dVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                ww4 ww4Var = this.f;
                ww4Var.d = 0.0f;
                ww4Var.i = 0.0f;
                m(new omc(this, i, (byte) 5));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        ww4 ww4Var = this.f;
        if (ww4Var != null) {
            ww4Var.f = this.U + this.M;
            return;
        }
        gb9 gb9Var = this.h;
        if (gb9Var != null) {
            gb9Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new k2d(this, (byte) 1));
        } else if (runnable != null) {
            post(new k2d(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        n2d n2dVar = this.d;
        if (n2dVar != null) {
            n2dVar.w = runnable;
            if (n2dVar.s && runnable != null) {
                n2dVar.w = null;
                runnable.run();
            }
        }
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.b0 = runnable;
            if (!m2dVar.a0 || runnable == null) {
                return;
            }
            m2dVar.b0 = null;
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
        mza mzaVar = this.P;
        if (mzaVar != null) {
            mzaVar.d();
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
                float f = 0.8f / bm.p;
                ww4 ww4Var = this.f;
                ww4Var.d = io4.z(motionEvent.getX(findPointerIndex), this.F, f, ww4Var.d);
                ww4 ww4Var2 = this.f;
                ww4Var2.i = io4.z(motionEvent.getY(findPointerIndex), this.G, f, ww4Var2.i);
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
        gb9 gb9Var = this.h;
        if (gb9Var != null) {
            gb9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        ww4 ww4Var = this.f;
        if (ww4Var != null) {
            ww4Var.g = f + this.N;
            return;
        }
        gb9 gb9Var = this.h;
        if (gb9Var != null) {
            gb9Var.setRotation(f + this.N);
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
        ww4 ww4Var = this.f;
        if (ww4Var != null) {
            ww4Var.j = f;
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
        ww4 ww4Var = this.f;
        if (ww4Var != null) {
            ww4Var.g = this.L + this.N;
            return;
        }
        gb9 gb9Var = this.h;
        if (gb9Var != null) {
            gb9Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(z4b z4bVar) {
        n2d n2dVar = this.d;
        if (n2dVar != null) {
            n2dVar.setStarParticlesView(z4bVar);
        }
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.setStarParticlesView(z4bVar);
        }
    }
}
