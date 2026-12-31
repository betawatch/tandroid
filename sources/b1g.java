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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class b1g extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public ata N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public ata S;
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
    public a1g d;
    public boolean d0;
    public z0g e;
    public final x0g e0;
    public lv4 f;
    public float f0;
    public Runnable g0;
    public d79 h;
    public float h0;
    public double i0;
    public long j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public final x0g n0;
    public int o0;
    public final y0g p0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [x0g] */
    /* JADX WARN: Type inference failed for: r0v3, types: [x0g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b1g(int i, Context context, boolean z) {
        super(context);
        lv4 lv4Var;
        this.H = -1;
        final byte b = 0;
        this.e0 = new Choreographer.FrameCallback(this) { // from class: x0g
            public final /* synthetic */ b1g b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                b1g b1gVar = this.b;
                switch (b2) {
                    case 0:
                        if (b1gVar.n) {
                            float min = b1gVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            b1gVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = b1gVar.a0;
                            float f2 = b1gVar.b0;
                            b1gVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            b1gVar.b0 = f2 * exp;
                            b1gVar.k();
                            if (Math.abs(b1gVar.b0) <= 0.5f) {
                                b1gVar.b0 = 0.0f;
                                b1gVar.d0 = false;
                                b1gVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(b1gVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (b1gVar.r && b1gVar.y && b1gVar.f != null) {
                            float min2 = b1gVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            b1gVar.j0 = j;
                            if (b1gVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = b1gVar.K;
                                float f4 = b1gVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = b1gVar.h0;
                                b1gVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                b1gVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + b1gVar.i0) % 6.283185307179586d;
                                b1gVar.i0 = d;
                                b1gVar.L = ((float) Math.sin(d)) * 9.0f;
                                b1gVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(b1gVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = 1.0f;
        final byte b2 = 1;
        this.n0 = new Choreographer.FrameCallback(this) { // from class: x0g
            public final /* synthetic */ b1g b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                b1g b1gVar = this.b;
                switch (b22) {
                    case 0:
                        if (b1gVar.n) {
                            float min = b1gVar.c0 == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            b1gVar.c0 = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = b1gVar.a0;
                            float f2 = b1gVar.b0;
                            b1gVar.a0 = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            b1gVar.b0 = f2 * exp;
                            b1gVar.k();
                            if (Math.abs(b1gVar.b0) <= 0.5f) {
                                b1gVar.b0 = 0.0f;
                                b1gVar.d0 = false;
                                b1gVar.c0 = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(b1gVar.e0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (b1gVar.r && b1gVar.y && b1gVar.f != null) {
                            float min2 = b1gVar.j0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            b1gVar.j0 = j;
                            if (b1gVar.H == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = b1gVar.K;
                                float f4 = b1gVar.f0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = b1gVar.h0;
                                b1gVar.K = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                b1gVar.h0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + b1gVar.i0) % 6.283185307179586d;
                                b1gVar.i0 = d;
                                b1gVar.L = ((float) Math.sin(d)) * 9.0f;
                                b1gVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(b1gVar.n0);
                            break;
                        }
                        break;
                }
            }
        };
        this.p0 = new y0g(this, (byte) 0);
        int M = pm.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && oia.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    z0g z0gVar = new z0g(this, context);
                    this.e = z0gVar;
                    lv4 lv4Var2 = z0gVar.b;
                    this.f = lv4Var2;
                    lv4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    a1g a1gVar = new a1g(this, context);
                    this.d = a1gVar;
                    this.f = a1gVar.a;
                    this.c = a1gVar;
                }
                lv4Var = this.f;
                if (lv4Var != null) {
                    lv4Var.z = ave.Ok;
                    lv4Var.A = ave.Pk;
                    lv4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        lv4Var = this.f;
        if (lv4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        a1g a1gVar = this.d;
        if (a1gVar != null) {
            a1gVar.setIdleAnimationEnabled(z);
        }
        z0g z0gVar = this.e;
        if (z0gVar != null) {
            z0gVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        a1g a1gVar = this.d;
        if (a1gVar != null) {
            a1gVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        a1g a1gVar = this.d;
        if (a1gVar != null) {
            a1gVar.setPaused(z);
        }
        z0g z0gVar = this.e;
        if (z0gVar != null) {
            z0gVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.N == null) {
            ata ataVar = new ata(new dn4(this.c.getScaleX()));
            this.N = ataVar;
            bta btaVar = new bta(f);
            btaVar.a(0.55f);
            btaVar.b(280.0f);
            ataVar.m = btaVar;
            this.N.f(0.001f);
            this.N.b(new w0g(this, (byte) 0));
            this.N.a(new nx0(this, (byte) 14));
        }
        this.N.c(f);
    }

    public final void b() {
        lv4 lv4Var = this.f;
        if (lv4Var == null) {
            return;
        }
        float f = this.K;
        float f2 = this.k0;
        float f3 = this.m0;
        lv4Var.d = of4.A(1.0f, f3, f2, f);
        lv4Var.i = of4.A(1.0f, f3, this.l0, this.L);
    }

    public final void c(b1g b1gVar) {
        lv4 lv4Var;
        if (b1gVar == null || (lv4Var = b1gVar.f) == null || this.f == null) {
            return;
        }
        this.K = lv4Var.d;
        this.L = lv4Var.i;
        b();
    }

    public final void d() {
        d79 d79Var = new d79(getContext());
        this.h = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d79 d79Var2 = this.h;
        short s = this.b;
        d79Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new p4f(this, (byte) 7));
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
                    this.M.setInterpolator(t43.h);
                    this.M.addUpdateListener(new fbb(this, (byte) 29));
                    this.M.addListener(new jsf(this, (byte) 12));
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
            ata ataVar = this.N;
            if (ataVar != null) {
                ataVar.d();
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
            a1g a1gVar = this.d;
            if (a1gVar != null) {
                a1gVar.N = 3.5f;
                a1gVar.a.h = a1gVar.M / 3.5f;
                a1gVar.f();
            }
            setIdleAnimationEnabled(false);
            lv4 lv4Var = this.f;
            this.K = lv4Var.d;
            this.L = lv4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                x0g x0gVar = this.n0;
                choreographer.removeFrameCallback(x0gVar);
                this.j0 = 0L;
                Choreographer.getInstance().postFrameCallback(x0gVar);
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
            a1g a1gVar = this.d;
            if (a1gVar != null) {
                a1gVar.setPaused(true);
                a1gVar.onPause();
            }
            z0g z0gVar = this.e;
            if (z0gVar != null) {
                z0gVar.o();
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
                d79 d79Var = this.h;
                if (d79Var != null) {
                    if (!z) {
                        this.x = d79Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            d79Var.d();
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
                x0g x0gVar = this.n0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(x0gVar);
                    this.j0 = 0L;
                    Choreographer.getInstance().postFrameCallback(x0gVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(x0gVar);
                    this.j0 = 0L;
                    this.h0 = 0.0f;
                }
            } else if (z) {
                lv4 lv4Var = this.f;
                lv4Var.d = 0.0f;
                lv4Var.i = 0.0f;
                m(new y9f(this, i, (byte) 8));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        lv4 lv4Var = this.f;
        if (lv4Var != null) {
            lv4Var.f = this.a0 + this.P;
            return;
        }
        d79 d79Var = this.h;
        if (d79Var != null) {
            d79Var.setRotationY(this.a0 + this.P);
        }
    }

    public final void l(Runnable runnable) {
        this.g0 = runnable;
        if (this.f != null) {
            m(new y0g(this, (byte) 1));
        } else if (runnable != null) {
            post(new y0g(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        a1g a1gVar = this.d;
        if (a1gVar != null) {
            a1gVar.w = runnable;
            if (a1gVar.s && runnable != null) {
                a1gVar.w = null;
                runnable.run();
            }
        }
        z0g z0gVar = this.e;
        if (z0gVar != null) {
            z0gVar.e0 = runnable;
            if (!z0gVar.d0 || runnable == null) {
                return;
            }
            z0gVar.e0 = null;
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
        ata ataVar = this.S;
        if (ataVar != null) {
            ataVar.d();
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
                float f = 0.8f / pm.p;
                lv4 lv4Var = this.f;
                lv4Var.d = of4.A(motionEvent.getX(findPointerIndex), this.I, f, lv4Var.d);
                lv4 lv4Var2 = this.f;
                lv4Var2.i = of4.A(motionEvent.getY(findPointerIndex), this.J, f, lv4Var2.i);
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
        d79 d79Var = this.h;
        if (d79Var != null) {
            d79Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.O = f;
        lv4 lv4Var = this.f;
        if (lv4Var != null) {
            lv4Var.g = f + this.Q;
            return;
        }
        d79 d79Var = this.h;
        if (d79Var != null) {
            d79Var.setRotation(f + this.Q);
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
        lv4 lv4Var = this.f;
        if (lv4Var != null) {
            lv4Var.j = f;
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
        lv4 lv4Var = this.f;
        if (lv4Var != null) {
            lv4Var.g = this.O + this.Q;
            return;
        }
        d79 d79Var = this.h;
        if (d79Var != null) {
            d79Var.setRotation(this.O + this.Q);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(gya gyaVar) {
        a1g a1gVar = this.d;
        if (a1gVar != null) {
            a1gVar.setStarParticlesView(gyaVar);
        }
        z0g z0gVar = this.e;
        if (z0gVar != null) {
            z0gVar.setStarParticlesView(gyaVar);
        }
    }
}
