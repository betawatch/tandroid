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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gxe extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public a8b N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public a8b S;
    public float T;
    public float U;
    public long V;
    public boolean W;
    public final int a;
    public float a0;
    public final short b;
    public float b0;
    public View c;
    public long c0;
    public fxe d;
    public boolean d0;
    public exe e;
    public final cxe e0;
    public z15 f;
    public float f0;
    public Runnable g0;
    public ti9 h;
    public float h0;
    public double i0;
    public long j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public final cxe n0;
    public int o0;
    public final dxe p0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [cxe] */
    /* JADX WARN: Type inference failed for: r0v3, types: [cxe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gxe(int i, Context context, boolean z) {
        super(context);
        z15 z15Var;
        this.H = -1;
        final byte b = 0;
        this.e0 = new Choreographer.FrameCallback(this) { // from class: cxe
            public final /* synthetic */ gxe b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                gxe gxeVar = this.b;
                switch (b2) {
                    case 0:
                        if (gxeVar.n) {
                            float min = gxeVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            gxeVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = gxeVar.a0;
                            float f2 = gxeVar.b0;
                            gxeVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            gxeVar.b0 = f2 * exp;
                            gxeVar.k();
                            if (Math.abs(gxeVar.b0) <= 0.5f) {
                                gxeVar.b0 = 0.0f;
                                gxeVar.d0 = false;
                                gxeVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(gxeVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (gxeVar.r && gxeVar.y && gxeVar.f != null) {
                            float min2 = gxeVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            gxeVar.j0 = j;
                            if (gxeVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = gxeVar.K;
                                float f4 = gxeVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = gxeVar.h0;
                                gxeVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                gxeVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + gxeVar.i0) % 6.283185307179586d;
                                gxeVar.i0 = d;
                                gxeVar.L = ((float) Math.sin(d)) * 9.0f;
                                gxeVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(gxeVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = 1.0f;
        final byte b2 = 1;
        this.n0 = new Choreographer.FrameCallback(this) { // from class: cxe
            public final /* synthetic */ gxe b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                gxe gxeVar = this.b;
                switch (b22) {
                    case 0:
                        if (gxeVar.n) {
                            float min = gxeVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            gxeVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = gxeVar.a0;
                            float f2 = gxeVar.b0;
                            gxeVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            gxeVar.b0 = f2 * exp;
                            gxeVar.k();
                            if (Math.abs(gxeVar.b0) <= 0.5f) {
                                gxeVar.b0 = 0.0f;
                                gxeVar.d0 = false;
                                gxeVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(gxeVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (gxeVar.r && gxeVar.y && gxeVar.f != null) {
                            float min2 = gxeVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            gxeVar.j0 = j;
                            if (gxeVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = gxeVar.K;
                                float f4 = gxeVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = gxeVar.h0;
                                gxeVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                gxeVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + gxeVar.i0) % 6.283185307179586d;
                                gxeVar.i0 = d;
                                gxeVar.L = ((float) Math.sin(d)) * 9.0f;
                                gxeVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(gxeVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.p0 = new dxe(this, (byte) 0);
        int M = an.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && pwa.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    exe exeVar = new exe(this, context);
                    this.e = exeVar;
                    z15 z15Var2 = exeVar.b;
                    this.f = z15Var2;
                    z15Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    fxe fxeVar = new fxe(this, context);
                    this.d = fxeVar;
                    this.f = fxeVar.a;
                    this.c = fxeVar;
                }
                z15Var = this.f;
                if (z15Var != null) {
                    z15Var.z = fqd.Ok;
                    z15Var.A = fqd.Pk;
                    z15Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        z15Var = this.f;
        if (z15Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        fxe fxeVar = this.d;
        if (fxeVar != null) {
            fxeVar.setIdleAnimationEnabled(z);
        }
        exe exeVar = this.e;
        if (exeVar != null) {
            exeVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        fxe fxeVar = this.d;
        if (fxeVar != null) {
            fxeVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        fxe fxeVar = this.d;
        if (fxeVar != null) {
            fxeVar.setPaused(z);
        }
        exe exeVar = this.e;
        if (exeVar != null) {
            exeVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.N == null) {
            a8b a8bVar = new a8b(new lt4(this.c.getScaleX()));
            this.N = a8bVar;
            b8b b8bVar = new b8b(f);
            b8bVar.a(0.55f);
            b8bVar.b(280.0f);
            a8bVar.m = b8bVar;
            this.N.f(0.001f);
            this.N.b(new bxe(this, (byte) 0));
            this.N.a(new yy0(this, (byte) 14));
        }
        this.N.c(f);
    }

    public final void b() {
        z15 z15Var = this.f;
        if (z15Var == null) {
            return;
        }
        float f = this.K;
        float f2 = this.k0;
        float f3 = this.m0;
        z15Var.d = jl4.z(1.0f, f3, f2, f);
        z15Var.i = jl4.z(1.0f, f3, this.l0, this.L);
    }

    public final void c(gxe gxeVar) {
        z15 z15Var;
        if (gxeVar == null || (z15Var = gxeVar.f) == null || this.f == null) {
            return;
        }
        this.K = z15Var.d;
        this.L = z15Var.i;
        b();
    }

    public final void d() {
        ti9 ti9Var = new ti9(getContext());
        this.h = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ti9 ti9Var2 = this.h;
        short s = this.b;
        ti9Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new w5e(this, (byte) 5));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.H != -1) {
            this.H = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (this.f != null) {
                if (z) {
                    this.k0 = (float) Math.IEEEremainder(r0.d - this.K, 360.0d);
                    this.l0 = (float) Math.IEEEremainder(this.f.i - this.L, 360.0d);
                    this.m0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(350L);
                    this.M.setInterpolator(c93.h);
                    this.M.addUpdateListener(new zqb(this, (byte) 29));
                    this.M.addListener(new ooe(this, (byte) 10));
                    this.M.start();
                } else {
                    this.m0 = 1.0f;
                    this.l0 = 0.0f;
                    this.k0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.M) != null) {
            valueAnimator.removeAllListeners();
            this.M.cancel();
            this.M = null;
            this.m0 = 1.0f;
            this.l0 = 0.0f;
            this.k0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            a8b a8bVar = this.N;
            if (a8bVar != null) {
                a8bVar.d();
                this.N = null;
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
        removeCallbacks(this.p0);
        setClickable(false);
        if (this.f != null) {
            fxe fxeVar = this.d;
            if (fxeVar != null) {
                fxeVar.N = 3.5f;
                fxeVar.a.h = fxeVar.M / 3.5f;
                fxeVar.f();
            }
            setIdleAnimationEnabled(false);
            z15 z15Var = this.f;
            this.K = z15Var.d;
            this.L = z15Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                cxe cxeVar = this.n0;
                choreographer.removeFrameCallback(cxeVar);
                this.j0 = 0L;
                Choreographer.getInstance().postFrameCallback(cxeVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.O;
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
            this.o0++;
            removeCallbacks(this.p0);
            Choreographer.getInstance().removeFrameCallback(this.n0);
            this.j0 = 0L;
            this.h0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            fxe fxeVar = this.d;
            if (fxeVar != null) {
                fxeVar.setPaused(true);
                fxeVar.onPause();
            }
            exe exeVar = this.e;
            if (exeVar != null) {
                exeVar.o();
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
            if (this.f0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.g0;
            this.g0 = null;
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
            int i = this.o0 + 1;
            this.o0 = i;
            if (this.f == null) {
                ti9 ti9Var = this.h;
                if (ti9Var != null) {
                    if (!z) {
                        this.x = ti9Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            ti9Var.d();
                        }
                        this.w = true;
                        return;
                    }
                }
                return;
            }
            removeCallbacks(this.p0);
            setIdleAnimationEnabled(false);
            if (this.y) {
                cxe cxeVar = this.n0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(cxeVar);
                    this.j0 = 0L;
                    Choreographer.getInstance().postFrameCallback(cxeVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(cxeVar);
                    this.j0 = 0L;
                    this.h0 = 0.0f;
                }
            } else if (z) {
                z15 z15Var = this.f;
                z15Var.d = 0.0f;
                z15Var.i = 0.0f;
                m(new vfe(this, i, (byte) 5));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        z15 z15Var = this.f;
        if (z15Var != null) {
            z15Var.f = this.a0 + this.P;
            return;
        }
        ti9 ti9Var = this.h;
        if (ti9Var != null) {
            ti9Var.setRotationY(this.a0 + this.P);
        }
    }

    public final void l(Runnable runnable) {
        this.g0 = runnable;
        if (this.f != null) {
            m(new dxe(this, (byte) 1));
        } else if (runnable != null) {
            post(new dxe(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        fxe fxeVar = this.d;
        if (fxeVar != null) {
            fxeVar.w = runnable;
            if (fxeVar.s && runnable != null) {
                fxeVar.w = null;
                runnable.run();
            }
        }
        exe exeVar = this.e;
        if (exeVar != null) {
            exeVar.e0 = runnable;
            if (!exeVar.d0 || runnable == null) {
                return;
            }
            exeVar.e0 = null;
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
        Choreographer.getInstance().removeFrameCallback(this.e0);
        a8b a8bVar = this.S;
        if (a8bVar != null) {
            a8bVar.d();
            this.S = null;
            setTranslationX(0.0f);
        }
        this.T = 0.0f;
        this.U = 0.0f;
        this.V = 0L;
        this.d0 = false;
        this.W = false;
        this.c0 = 0L;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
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
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.M.cancel();
                this.M = null;
            }
            this.h0 = 0.0f;
            this.H = motionEvent.getPointerId(0);
            this.I = motionEvent.getX();
            this.J = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a(3.0f);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.H);
                if (findPointerIndex < 0) {
                    e(true);
                    return true;
                }
                float f = 0.8f / an.p;
                z15 z15Var = this.f;
                z15Var.d = jl4.z(motionEvent.getX(findPointerIndex), this.I, f, z15Var.d);
                z15 z15Var2 = this.f;
                z15Var2.i = jl4.z(motionEvent.getY(findPointerIndex), this.J, f, z15Var2.i);
                this.I = motionEvent.getX(findPointerIndex);
                this.J = motionEvent.getY(findPointerIndex);
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    if (this.H == -1) {
                        return false;
                    }
                } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.H) {
                    int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.H = motionEvent.getPointerId(i);
                    this.I = motionEvent.getX(i);
                    this.J = motionEvent.getY(i);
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
        this.f0 = f;
        g();
        setEnabled(false);
        ti9 ti9Var = this.h;
        if (ti9Var != null) {
            ti9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.O = f;
        z15 z15Var = this.f;
        if (z15Var != null) {
            z15Var.g = f + this.Q;
            return;
        }
        ti9 ti9Var = this.h;
        if (ti9Var != null) {
            ti9Var.setRotation(f + this.Q);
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
        z15 z15Var = this.f;
        if (z15Var != null) {
            z15Var.j = f;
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
        this.P = f2 * (-720.0f);
        this.Q = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        z15 z15Var = this.f;
        if (z15Var != null) {
            z15Var.g = this.O + this.Q;
            return;
        }
        ti9 ti9Var = this.h;
        if (ti9Var != null) {
            ti9Var.setRotation(this.O + this.Q);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(odb odbVar) {
        fxe fxeVar = this.d;
        if (fxeVar != null) {
            fxeVar.setStarParticlesView(odbVar);
        }
        exe exeVar = this.e;
        if (exeVar != null) {
            exeVar.setStarParticlesView(odbVar);
        }
    }
}
