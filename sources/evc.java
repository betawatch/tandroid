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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class evc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public qsa K;
    public float L;
    public float M;
    public float N;
    public float O;
    public qsa P;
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
    public final zuc b0;
    public View c;
    public float c0;
    public cvc d;
    public Runnable d0;
    public bvc e;
    public float e0;
    public au4 f;
    public double f0;
    public long g0;
    public t49 h;
    public float h0;
    public float i0;
    public float j0;
    public final zuc k0;
    public int l0;
    public final avc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [zuc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [zuc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public evc(int i, Context context, boolean z) {
        super(context);
        au4 au4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: zuc
            public final /* synthetic */ evc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                evc evcVar = this.b;
                switch (b2) {
                    case 0:
                        if (evcVar.n) {
                            float min = evcVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            evcVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = evcVar.U;
                            float f2 = evcVar.V;
                            evcVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            evcVar.V = f2 * exp;
                            evcVar.k();
                            if (Math.abs(evcVar.V) <= 0.5f) {
                                evcVar.V = 0.0f;
                                evcVar.a0 = false;
                                evcVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(evcVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (evcVar.r && evcVar.y && evcVar.f != null) {
                            float min2 = evcVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            evcVar.g0 = j;
                            if (evcVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = evcVar.H;
                                float f4 = evcVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = evcVar.e0;
                                evcVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                evcVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + evcVar.f0) % 6.283185307179586d;
                                evcVar.f0 = d;
                                evcVar.I = ((float) Math.sin(d)) * 9.0f;
                                evcVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(evcVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: zuc
            public final /* synthetic */ evc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                evc evcVar = this.b;
                switch (b22) {
                    case 0:
                        if (evcVar.n) {
                            float min = evcVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            evcVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = evcVar.U;
                            float f2 = evcVar.V;
                            evcVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            evcVar.V = f2 * exp;
                            evcVar.k();
                            if (Math.abs(evcVar.V) <= 0.5f) {
                                evcVar.V = 0.0f;
                                evcVar.a0 = false;
                                evcVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(evcVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (evcVar.r && evcVar.y && evcVar.f != null) {
                            float min2 = evcVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            evcVar.g0 = j;
                            if (evcVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = evcVar.H;
                                float f4 = evcVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = evcVar.e0;
                                evcVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                evcVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + evcVar.f0) % 6.283185307179586d;
                                evcVar.f0 = d;
                                evcVar.I = ((float) Math.sin(d)) * 9.0f;
                                evcVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(evcVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new avc(this, (byte) 0);
        int L = hm.L(i);
        this.a = L;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && rha.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    bvc bvcVar = new bvc(this, context);
                    this.e = bvcVar;
                    au4 au4Var2 = bvcVar.b;
                    this.f = au4Var2;
                    au4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    cvc cvcVar = new cvc(this, context);
                    this.d = cvcVar;
                    this.f = cvcVar.a;
                    this.c = cvcVar;
                }
                au4Var = this.f;
                if (au4Var != null) {
                    au4Var.z = brb.Wk;
                    au4Var.A = brb.Xk;
                    au4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(L, L, 17));
            }
        }
        d();
        au4Var = this.f;
        if (au4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(L, L, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        cvc cvcVar = this.d;
        if (cvcVar != null) {
            cvcVar.setIdleAnimationEnabled(z);
        }
        bvc bvcVar = this.e;
        if (bvcVar != null) {
            bvcVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        cvc cvcVar = this.d;
        if (cvcVar != null) {
            cvcVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        cvc cvcVar = this.d;
        if (cvcVar != null) {
            cvcVar.setPaused(z);
        }
        bvc bvcVar = this.e;
        if (bvcVar != null) {
            bvcVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            qsa qsaVar = new qsa(new bm4(this.c.getScaleX()));
            this.K = qsaVar;
            rsa rsaVar = new rsa(f);
            rsaVar.a(0.55f);
            rsaVar.b(280.0f);
            qsaVar.m = rsaVar;
            this.K.f(0.001f);
            this.K.b(new yuc(this, (byte) 0));
            this.K.a(new hx0(this, (byte) 13));
        }
        this.K.c(f);
    }

    public final void b() {
        au4 au4Var = this.f;
        if (au4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        au4Var.d = te4.A(1.0f, f3, f2, f);
        au4Var.i = te4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(evc evcVar) {
        au4 au4Var;
        if (evcVar == null || (au4Var = evcVar.f) == null || this.f == null) {
            return;
        }
        this.H = au4Var.d;
        this.I = au4Var.i;
        b();
    }

    public final void d() {
        t49 t49Var = new t49(getContext());
        this.h = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        t49 t49Var2 = this.h;
        short s = this.b;
        t49Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().F(0);
        this.c = this.h;
        setOnClickListener(new ama(this, (byte) 29));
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
                    this.J.setInterpolator(r53.h);
                    this.J.addUpdateListener(new w1c(this, (byte) 15));
                    this.J.addListener(new dvc(this, b));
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
            qsa qsaVar = this.K;
            if (qsaVar != null) {
                qsaVar.d();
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
            cvc cvcVar = this.d;
            if (cvcVar != null) {
                cvcVar.K = 3.5f;
                cvcVar.a.h = cvcVar.J / 3.5f;
                cvcVar.f();
            }
            setIdleAnimationEnabled(false);
            au4 au4Var = this.f;
            this.H = au4Var.d;
            this.I = au4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                zuc zucVar = this.k0;
                choreographer.removeFrameCallback(zucVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(zucVar);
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
            cvc cvcVar = this.d;
            if (cvcVar != null) {
                cvcVar.setPaused(true);
                cvcVar.onPause();
            }
            bvc bvcVar = this.e;
            if (bvcVar != null) {
                bvcVar.o();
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
                this.h.getAnimatedDrawable().F(1);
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
                t49 t49Var = this.h;
                if (t49Var != null) {
                    if (!z) {
                        this.x = t49Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            t49Var.d();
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
                zuc zucVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(zucVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(zucVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(zucVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                au4 au4Var = this.f;
                au4Var.d = 0.0f;
                au4Var.i = 0.0f;
                m(new rg7((Object) this, i, (byte) 29));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        au4 au4Var = this.f;
        if (au4Var != null) {
            au4Var.f = this.U + this.M;
            return;
        }
        t49 t49Var = this.h;
        if (t49Var != null) {
            t49Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new avc(this, (byte) 1));
        } else if (runnable != null) {
            post(new avc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        cvc cvcVar = this.d;
        if (cvcVar != null) {
            cvcVar.w = runnable;
            if (cvcVar.s && runnable != null) {
                cvcVar.w = null;
                runnable.run();
            }
        }
        bvc bvcVar = this.e;
        if (bvcVar != null) {
            bvcVar.b0 = runnable;
            if (!bvcVar.a0 || runnable == null) {
                return;
            }
            bvcVar.b0 = null;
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
        qsa qsaVar = this.P;
        if (qsaVar != null) {
            qsaVar.d();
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
                float f = 0.8f / hm.p;
                au4 au4Var = this.f;
                au4Var.d = te4.A(motionEvent.getX(findPointerIndex), this.F, f, au4Var.d);
                au4 au4Var2 = this.f;
                au4Var2.i = te4.A(motionEvent.getY(findPointerIndex), this.G, f, au4Var2.i);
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
        t49 t49Var = this.h;
        if (t49Var != null) {
            t49Var.getAnimatedDrawable().F(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        au4 au4Var = this.f;
        if (au4Var != null) {
            au4Var.g = f + this.N;
            return;
        }
        t49 t49Var = this.h;
        if (t49Var != null) {
            t49Var.setRotation(f + this.N);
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
        au4 au4Var = this.f;
        if (au4Var != null) {
            au4Var.j = f;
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
        au4 au4Var = this.f;
        if (au4Var != null) {
            au4Var.g = this.L + this.N;
            return;
        }
        t49 t49Var = this.h;
        if (t49Var != null) {
            t49Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(zxa zxaVar) {
        cvc cvcVar = this.d;
        if (cvcVar != null) {
            cvcVar.setStarParticlesView(zxaVar);
        }
        bvc bvcVar = this.e;
        if (bvcVar != null) {
            bvcVar.setStarParticlesView(zxaVar);
        }
    }
}
