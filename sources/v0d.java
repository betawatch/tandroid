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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class v0d extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public fya K;
    public float L;
    public float M;
    public float N;
    public float O;
    public fya P;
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
    public final q0d b0;
    public View c;
    public float c0;
    public u0d d;
    public Runnable d0;
    public t0d e;
    public float e0;
    public jw4 f;
    public double f0;
    public long g0;
    public la9 h;
    public float h0;
    public float i0;
    public float j0;
    public final q0d k0;
    public int l0;
    public final r0d m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [q0d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [q0d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v0d(int i, Context context, boolean z) {
        super(context);
        jw4 jw4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: q0d
            public final /* synthetic */ v0d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                v0d v0dVar = this.b;
                switch (b2) {
                    case 0:
                        if (v0dVar.n) {
                            float min = v0dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            v0dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = v0dVar.U;
                            float f2 = v0dVar.V;
                            v0dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            v0dVar.V = f2 * exp;
                            v0dVar.k();
                            if (Math.abs(v0dVar.V) <= 0.5f) {
                                v0dVar.V = 0.0f;
                                v0dVar.a0 = false;
                                v0dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(v0dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (v0dVar.r && v0dVar.y && v0dVar.f != null) {
                            float min2 = v0dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            v0dVar.g0 = j;
                            if (v0dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = v0dVar.H;
                                float f4 = v0dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = v0dVar.e0;
                                v0dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                v0dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + v0dVar.f0) % 6.283185307179586d;
                                v0dVar.f0 = d;
                                v0dVar.I = ((float) Math.sin(d)) * 9.0f;
                                v0dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(v0dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: q0d
            public final /* synthetic */ v0d b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                v0d v0dVar = this.b;
                switch (b22) {
                    case 0:
                        if (v0dVar.n) {
                            float min = v0dVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            v0dVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = v0dVar.U;
                            float f2 = v0dVar.V;
                            v0dVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            v0dVar.V = f2 * exp;
                            v0dVar.k();
                            if (Math.abs(v0dVar.V) <= 0.5f) {
                                v0dVar.V = 0.0f;
                                v0dVar.a0 = false;
                                v0dVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(v0dVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (v0dVar.r && v0dVar.y && v0dVar.f != null) {
                            float min2 = v0dVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            v0dVar.g0 = j;
                            if (v0dVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = v0dVar.H;
                                float f4 = v0dVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = v0dVar.e0;
                                v0dVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                v0dVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + v0dVar.f0) % 6.283185307179586d;
                                v0dVar.f0 = d;
                                v0dVar.I = ((float) Math.sin(d)) * 9.0f;
                                v0dVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(v0dVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new r0d(this, (byte) 0);
        int M = bm.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && bna.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    t0d t0dVar = new t0d(this, context);
                    this.e = t0dVar;
                    jw4 jw4Var2 = t0dVar.b;
                    this.f = jw4Var2;
                    jw4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    u0d u0dVar = new u0d(this, context);
                    this.d = u0dVar;
                    this.f = u0dVar.a;
                    this.c = u0dVar;
                }
                jw4Var = this.f;
                if (jw4Var != null) {
                    jw4Var.z = nwb.Uk;
                    jw4Var.A = nwb.Vk;
                    jw4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        jw4Var = this.f;
        if (jw4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        u0d u0dVar = this.d;
        if (u0dVar != null) {
            u0dVar.setIdleAnimationEnabled(z);
        }
        t0d t0dVar = this.e;
        if (t0dVar != null) {
            t0dVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        u0d u0dVar = this.d;
        if (u0dVar != null) {
            u0dVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        u0d u0dVar = this.d;
        if (u0dVar != null) {
            u0dVar.setPaused(z);
        }
        t0d t0dVar = this.e;
        if (t0dVar != null) {
            t0dVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            fya fyaVar = new fya(new fo4(this.c.getScaleX()));
            this.K = fyaVar;
            gya gyaVar = new gya(f);
            gyaVar.a(0.55f);
            gyaVar.b(280.0f);
            fyaVar.m = gyaVar;
            this.K.f(0.001f);
            this.K.b(new p0d(this, (byte) 0));
            this.K.a(new qx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        jw4 jw4Var = this.f;
        if (jw4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        jw4Var.d = bh4.A(1.0f, f3, f2, f);
        jw4Var.i = bh4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(v0d v0dVar) {
        jw4 jw4Var;
        if (v0dVar == null || (jw4Var = v0dVar.f) == null || this.f == null) {
            return;
        }
        this.H = jw4Var.d;
        this.I = jw4Var.i;
        b();
    }

    public final void d() {
        la9 la9Var = new la9(getContext());
        this.h = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        la9 la9Var2 = this.h;
        short s = this.b;
        la9Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new s0d(this, (byte) 0));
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
                    this.J.setInterpolator(t63.h);
                    this.J.addUpdateListener(new whb(this, (byte) 25));
                    this.J.addListener(new mvc(this, (byte) 6));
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
            fya fyaVar = this.K;
            if (fyaVar != null) {
                fyaVar.d();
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
            u0d u0dVar = this.d;
            if (u0dVar != null) {
                u0dVar.K = 3.5f;
                u0dVar.a.h = u0dVar.J / 3.5f;
                u0dVar.f();
            }
            setIdleAnimationEnabled(false);
            jw4 jw4Var = this.f;
            this.H = jw4Var.d;
            this.I = jw4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                q0d q0dVar = this.k0;
                choreographer.removeFrameCallback(q0dVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(q0dVar);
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
            u0d u0dVar = this.d;
            if (u0dVar != null) {
                u0dVar.setPaused(true);
                u0dVar.onPause();
            }
            t0d t0dVar = this.e;
            if (t0dVar != null) {
                t0dVar.o();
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
                la9 la9Var = this.h;
                if (la9Var != null) {
                    if (!z) {
                        this.x = la9Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            la9Var.d();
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
                q0d q0dVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(q0dVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(q0dVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(q0dVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                jw4 jw4Var = this.f;
                jw4Var.d = 0.0f;
                jw4Var.i = 0.0f;
                m(new xkc(this, i, (byte) 5));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        jw4 jw4Var = this.f;
        if (jw4Var != null) {
            jw4Var.f = this.U + this.M;
            return;
        }
        la9 la9Var = this.h;
        if (la9Var != null) {
            la9Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new r0d(this, (byte) 1));
        } else if (runnable != null) {
            post(new r0d(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        u0d u0dVar = this.d;
        if (u0dVar != null) {
            u0dVar.w = runnable;
            if (u0dVar.s && runnable != null) {
                u0dVar.w = null;
                runnable.run();
            }
        }
        t0d t0dVar = this.e;
        if (t0dVar != null) {
            t0dVar.b0 = runnable;
            if (!t0dVar.a0 || runnable == null) {
                return;
            }
            t0dVar.b0 = null;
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
        fya fyaVar = this.P;
        if (fyaVar != null) {
            fyaVar.d();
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
                jw4 jw4Var = this.f;
                jw4Var.d = bh4.A(motionEvent.getX(findPointerIndex), this.F, f, jw4Var.d);
                jw4 jw4Var2 = this.f;
                jw4Var2.i = bh4.A(motionEvent.getY(findPointerIndex), this.G, f, jw4Var2.i);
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
        la9 la9Var = this.h;
        if (la9Var != null) {
            la9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        jw4 jw4Var = this.f;
        if (jw4Var != null) {
            jw4Var.g = f + this.N;
            return;
        }
        la9 la9Var = this.h;
        if (la9Var != null) {
            la9Var.setRotation(f + this.N);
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
        jw4 jw4Var = this.f;
        if (jw4Var != null) {
            jw4Var.j = f;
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
        jw4 jw4Var = this.f;
        if (jw4Var != null) {
            jw4Var.g = this.L + this.N;
            return;
        }
        la9 la9Var = this.h;
        if (la9Var != null) {
            la9Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(o3b o3bVar) {
        u0d u0dVar = this.d;
        if (u0dVar != null) {
            u0dVar.setStarParticlesView(o3bVar);
        }
        t0d t0dVar = this.e;
        if (t0dVar != null) {
            t0dVar.setStarParticlesView(o3bVar);
        }
    }
}
