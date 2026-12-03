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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class eyc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public mva K;
    public float L;
    public float M;
    public float N;
    public float O;
    public mva P;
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
    public final zxc b0;
    public View c;
    public float c0;
    public cyc d;
    public Runnable d0;
    public byc e;
    public float e0;
    public pv4 f;
    public double f0;
    public long g0;
    public n79 h;
    public float h0;
    public float i0;
    public float j0;
    public final zxc k0;
    public int l0;
    public final ayc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [zxc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [zxc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eyc(int i, Context context, boolean z) {
        super(context);
        pv4 pv4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: zxc
            public final /* synthetic */ eyc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                eyc eycVar = this.b;
                switch (b2) {
                    case 0:
                        if (eycVar.n) {
                            float min = eycVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            eycVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = eycVar.U;
                            float f2 = eycVar.V;
                            eycVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            eycVar.V = f2 * exp;
                            eycVar.k();
                            if (Math.abs(eycVar.V) <= 0.5f) {
                                eycVar.V = 0.0f;
                                eycVar.a0 = false;
                                eycVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(eycVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (eycVar.r && eycVar.y && eycVar.f != null) {
                            float min2 = eycVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            eycVar.g0 = j;
                            if (eycVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = eycVar.H;
                                float f4 = eycVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = eycVar.e0;
                                eycVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                eycVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + eycVar.f0) % 6.283185307179586d;
                                eycVar.f0 = d;
                                eycVar.I = ((float) Math.sin(d)) * 9.0f;
                                eycVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(eycVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: zxc
            public final /* synthetic */ eyc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                eyc eycVar = this.b;
                switch (b22) {
                    case 0:
                        if (eycVar.n) {
                            float min = eycVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            eycVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = eycVar.U;
                            float f2 = eycVar.V;
                            eycVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            eycVar.V = f2 * exp;
                            eycVar.k();
                            if (Math.abs(eycVar.V) <= 0.5f) {
                                eycVar.V = 0.0f;
                                eycVar.a0 = false;
                                eycVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(eycVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (eycVar.r && eycVar.y && eycVar.f != null) {
                            float min2 = eycVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            eycVar.g0 = j;
                            if (eycVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = eycVar.H;
                                float f4 = eycVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = eycVar.e0;
                                eycVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                eycVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + eycVar.f0) % 6.283185307179586d;
                                eycVar.f0 = d;
                                eycVar.I = ((float) Math.sin(d)) * 9.0f;
                                eycVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(eycVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new ayc(this, (byte) 0);
        int M = ol.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && lka.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    byc bycVar = new byc(this, context);
                    this.e = bycVar;
                    pv4 pv4Var2 = bycVar.b;
                    this.f = pv4Var2;
                    pv4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    cyc cycVar = new cyc(this, context);
                    this.d = cycVar;
                    this.f = cycVar.a;
                    this.c = cycVar;
                }
                pv4Var = this.f;
                if (pv4Var != null) {
                    pv4Var.z = wtb.Wk;
                    pv4Var.A = wtb.Xk;
                    pv4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        pv4Var = this.f;
        if (pv4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        cyc cycVar = this.d;
        if (cycVar != null) {
            cycVar.setIdleAnimationEnabled(z);
        }
        byc bycVar = this.e;
        if (bycVar != null) {
            bycVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        cyc cycVar = this.d;
        if (cycVar != null) {
            cycVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        cyc cycVar = this.d;
        if (cycVar != null) {
            cycVar.setPaused(z);
        }
        byc bycVar = this.e;
        if (bycVar != null) {
            bycVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            mva mvaVar = new mva(new on4(this.c.getScaleX()));
            this.K = mvaVar;
            nva nvaVar = new nva(f);
            nvaVar.a(0.55f);
            nvaVar.b(280.0f);
            mvaVar.m = nvaVar;
            this.K.f(0.001f);
            this.K.b(new yxc(this, (byte) 0));
            this.K.a(new fx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        pv4 pv4Var = this.f;
        if (pv4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        pv4Var.d = ig4.A(1.0f, f3, f2, f);
        pv4Var.i = ig4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(eyc eycVar) {
        pv4 pv4Var;
        if (eycVar == null || (pv4Var = eycVar.f) == null || this.f == null) {
            return;
        }
        this.H = pv4Var.d;
        this.I = pv4Var.i;
        b();
    }

    public final void d() {
        n79 n79Var = new n79(getContext());
        this.h = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        n79 n79Var2 = this.h;
        short s = this.b;
        n79Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new fya(this, (byte) 26));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            byte b = 0;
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
                    this.J.setInterpolator(j63.h);
                    this.J.addUpdateListener(new s2c(this, (byte) 17));
                    this.J.addListener(new dyc(this, b));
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
            mva mvaVar = this.K;
            if (mvaVar != null) {
                mvaVar.d();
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
            cyc cycVar = this.d;
            if (cycVar != null) {
                cycVar.K = 3.5f;
                cycVar.a.h = cycVar.J / 3.5f;
                cycVar.f();
            }
            setIdleAnimationEnabled(false);
            pv4 pv4Var = this.f;
            this.H = pv4Var.d;
            this.I = pv4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                zxc zxcVar = this.k0;
                choreographer.removeFrameCallback(zxcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(zxcVar);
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
            cyc cycVar = this.d;
            if (cycVar != null) {
                cycVar.setPaused(true);
                cycVar.onPause();
            }
            byc bycVar = this.e;
            if (bycVar != null) {
                bycVar.o();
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
        byte b = 1;
        boolean z = !this.s && this.n && isShown() && getWindowVisibility() == 0 && hasWindowFocus();
        if (this.r != z) {
            this.r = z;
            if (!z) {
                e(false);
            }
            int i = this.l0 + 1;
            this.l0 = i;
            if (this.f == null) {
                n79 n79Var = this.h;
                if (n79Var != null) {
                    if (!z) {
                        this.x = n79Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            n79Var.d();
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
                zxc zxcVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(zxcVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(zxcVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(zxcVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                pv4 pv4Var = this.f;
                pv4Var.d = 0.0f;
                pv4Var.i = 0.0f;
                m(new zwc(this, i, b));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        pv4 pv4Var = this.f;
        if (pv4Var != null) {
            pv4Var.f = this.U + this.M;
            return;
        }
        n79 n79Var = this.h;
        if (n79Var != null) {
            n79Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new ayc(this, (byte) 1));
        } else if (runnable != null) {
            post(new ayc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        cyc cycVar = this.d;
        if (cycVar != null) {
            cycVar.w = runnable;
            if (cycVar.s && runnable != null) {
                cycVar.w = null;
                runnable.run();
            }
        }
        byc bycVar = this.e;
        if (bycVar != null) {
            bycVar.b0 = runnable;
            if (!bycVar.a0 || runnable == null) {
                return;
            }
            bycVar.b0 = null;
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
        mva mvaVar = this.P;
        if (mvaVar != null) {
            mvaVar.d();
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
                float f = 0.8f / ol.p;
                pv4 pv4Var = this.f;
                pv4Var.d = ig4.A(motionEvent.getX(findPointerIndex), this.F, f, pv4Var.d);
                pv4 pv4Var2 = this.f;
                pv4Var2.i = ig4.A(motionEvent.getY(findPointerIndex), this.G, f, pv4Var2.i);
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
        n79 n79Var = this.h;
        if (n79Var != null) {
            n79Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        pv4 pv4Var = this.f;
        if (pv4Var != null) {
            pv4Var.g = f + this.N;
            return;
        }
        n79 n79Var = this.h;
        if (n79Var != null) {
            n79Var.setRotation(f + this.N);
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
        pv4 pv4Var = this.f;
        if (pv4Var != null) {
            pv4Var.j = f;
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
        pv4 pv4Var = this.f;
        if (pv4Var != null) {
            pv4Var.g = this.L + this.N;
            return;
        }
        n79 n79Var = this.h;
        if (n79Var != null) {
            n79Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(w0b w0bVar) {
        cyc cycVar = this.d;
        if (cycVar != null) {
            cycVar.setStarParticlesView(w0bVar);
        }
        byc bycVar = this.e;
        if (bycVar != null) {
            bycVar.setStarParticlesView(w0bVar);
        }
    }
}
