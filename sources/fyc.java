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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class fyc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public nva K;
    public float L;
    public float M;
    public float N;
    public float O;
    public nva P;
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
    public final ayc b0;
    public View c;
    public float c0;
    public dyc d;
    public Runnable d0;
    public cyc e;
    public float e0;
    public qv4 f;
    public double f0;
    public long g0;
    public o79 h;
    public float h0;
    public float i0;
    public float j0;
    public final ayc k0;
    public int l0;
    public final byc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /* JADX WARN: Type inference failed for: r0v1, types: [ayc] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ayc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fyc(int i, Context context, boolean z) {
        super(context);
        qv4 qv4Var;
        this.E = -1;
        final byte b = 0;
        this.b0 = new Choreographer.FrameCallback(this) { // from class: ayc
            public final /* synthetic */ fyc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b2 = b;
                fyc fycVar = this.b;
                switch (b2) {
                    case 0:
                        if (fycVar.n) {
                            float min = fycVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            fycVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = fycVar.U;
                            float f2 = fycVar.V;
                            fycVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            fycVar.V = f2 * exp;
                            fycVar.k();
                            if (Math.abs(fycVar.V) <= 0.5f) {
                                fycVar.V = 0.0f;
                                fycVar.a0 = false;
                                fycVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(fycVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (fycVar.r && fycVar.y && fycVar.f != null) {
                            float min2 = fycVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            fycVar.g0 = j;
                            if (fycVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = fycVar.H;
                                float f4 = fycVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = fycVar.e0;
                                fycVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                fycVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + fycVar.f0) % 6.283185307179586d;
                                fycVar.f0 = d;
                                fycVar.I = ((float) Math.sin(d)) * 9.0f;
                                fycVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(fycVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.j0 = 1.0f;
        final byte b2 = 1;
        this.k0 = new Choreographer.FrameCallback(this) { // from class: ayc
            public final /* synthetic */ fyc b;

            {
                this.b = this;
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                byte b22 = b2;
                fyc fycVar = this.b;
                switch (b22) {
                    case 0:
                        if (fycVar.n) {
                            float min = fycVar.W == 0 ? 0.016666668f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            fycVar.W = j;
                            float exp = (float) Math.exp((-min) / 0.55f);
                            float f = fycVar.U;
                            float f2 = fycVar.V;
                            fycVar.U = (((1.0f - exp) * (0.55f * f2)) + f) % 360.0f;
                            fycVar.V = f2 * exp;
                            fycVar.k();
                            if (Math.abs(fycVar.V) <= 0.5f) {
                                fycVar.V = 0.0f;
                                fycVar.a0 = false;
                                fycVar.W = 0L;
                                break;
                            } else {
                                Choreographer.getInstance().postFrameCallback(fycVar.b0);
                                break;
                            }
                        }
                        break;
                    default:
                        if (fycVar.r && fycVar.y && fycVar.f != null) {
                            float min2 = fycVar.g0 == 0 ? 0.0f : Math.min(0.05f, (j - r8) / 1.0E9f);
                            fycVar.g0 = j;
                            if (fycVar.E == -1) {
                                float exp2 = (float) Math.exp((-min2) / 0.75f);
                                float f3 = fycVar.H;
                                float f4 = fycVar.c0;
                                if (f4 == 0.0f) {
                                    f4 = -18.0f;
                                }
                                float f5 = (f4 * min2) + f3;
                                float f6 = fycVar.e0;
                                fycVar.H = (((1.0f - exp2) * (0.75f * f6)) + f5) % 360.0f;
                                fycVar.e0 = f6 * exp2;
                                double d = ((((min2 * 3.141592653589793d) * 2.0d) / 8.0d) + fycVar.f0) % 6.283185307179586d;
                                fycVar.f0 = d;
                                fycVar.I = ((float) Math.sin(d)) * 9.0f;
                                fycVar.b();
                            }
                            Choreographer.getInstance().postFrameCallback(fycVar.k0);
                            break;
                        }
                        break;
                }
            }
        };
        this.m0 = new byc(this, (byte) 0);
        int M = ol.M(i);
        this.a = M;
        this.b = i;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if ((powerManager == null || !powerManager.isPowerSaveMode()) && mka.o() != 0) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ConfigurationInfo deviceConfigurationInfo = activityManager == null ? null : activityManager.getDeviceConfigurationInfo();
            if (deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                if (z) {
                    cyc cycVar = new cyc(this, context);
                    this.e = cycVar;
                    qv4 qv4Var2 = cycVar.b;
                    this.f = qv4Var2;
                    qv4Var2.h = 0.2857143f;
                    this.c = this.e;
                } else {
                    dyc dycVar = new dyc(this, context);
                    this.d = dycVar;
                    this.f = dycVar.a;
                    this.c = dycVar;
                }
                qv4Var = this.f;
                if (qv4Var != null) {
                    qv4Var.z = xtb.Wk;
                    qv4Var.A = xtb.Xk;
                    qv4Var.b();
                    setIdleAnimationEnabled(false);
                }
                addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
            }
        }
        d();
        qv4Var = this.f;
        if (qv4Var != null) {
        }
        addView(this.c, new FrameLayout.LayoutParams(M, M, 17));
    }

    private void setIdleAnimationEnabled(boolean z) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setIdleAnimationEnabled(z);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setPaused(z);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            nva nvaVar = new nva(new pn4(this.c.getScaleX()));
            this.K = nvaVar;
            ova ovaVar = new ova(f);
            ovaVar.a(0.55f);
            ovaVar.b(280.0f);
            nvaVar.m = ovaVar;
            this.K.f(0.001f);
            this.K.b(new zxc(this, (byte) 0));
            this.K.a(new fx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        qv4 qv4Var = this.f;
        if (qv4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        qv4Var.d = jg4.A(1.0f, f3, f2, f);
        qv4Var.i = jg4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(fyc fycVar) {
        qv4 qv4Var;
        if (fycVar == null || (qv4Var = fycVar.f) == null || this.f == null) {
            return;
        }
        this.H = qv4Var.d;
        this.I = qv4Var.i;
        b();
    }

    public final void d() {
        o79 o79Var = new o79(getContext());
        this.h = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        o79 o79Var2 = this.h;
        short s = this.b;
        o79Var2.f(R.raw.wallet_diamond_blue, s, s, null);
        this.h.getAnimatedDrawable().F(0);
        this.c = this.h;
        setOnClickListener(new gya(this, (byte) 26));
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
                    this.J.addUpdateListener(new t2c(this, (byte) 17));
                    this.J.addListener(new eyc(this, b));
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
            nva nvaVar = this.K;
            if (nvaVar != null) {
                nvaVar.d();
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
            dyc dycVar = this.d;
            if (dycVar != null) {
                dycVar.K = 3.5f;
                dycVar.a.h = dycVar.J / 3.5f;
                dycVar.f();
            }
            setIdleAnimationEnabled(false);
            qv4 qv4Var = this.f;
            this.H = qv4Var.d;
            this.I = qv4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                ayc aycVar = this.k0;
                choreographer.removeFrameCallback(aycVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(aycVar);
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
            dyc dycVar = this.d;
            if (dycVar != null) {
                dycVar.setPaused(true);
                dycVar.onPause();
            }
            cyc cycVar = this.e;
            if (cycVar != null) {
                cycVar.o();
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
                o79 o79Var = this.h;
                if (o79Var != null) {
                    if (!z) {
                        this.x = o79Var.b();
                        this.h.i();
                        return;
                    } else {
                        if (!this.w || this.x) {
                            o79Var.d();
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
                ayc aycVar = this.k0;
                if (z) {
                    Choreographer.getInstance().removeFrameCallback(aycVar);
                    this.g0 = 0L;
                    Choreographer.getInstance().postFrameCallback(aycVar);
                } else {
                    Choreographer.getInstance().removeFrameCallback(aycVar);
                    this.g0 = 0L;
                    this.e0 = 0.0f;
                }
            } else if (z) {
                qv4 qv4Var = this.f;
                qv4Var.d = 0.0f;
                qv4Var.i = 0.0f;
                m(new axc(this, i, b));
            }
            setRendererPaused(!z);
        }
    }

    public final void k() {
        qv4 qv4Var = this.f;
        if (qv4Var != null) {
            qv4Var.f = this.U + this.M;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new byc(this, (byte) 1));
        } else if (runnable != null) {
            post(new byc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.w = runnable;
            if (dycVar.s && runnable != null) {
                dycVar.w = null;
                runnable.run();
            }
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.b0 = runnable;
            if (!cycVar.a0 || runnable == null) {
                return;
            }
            cycVar.b0 = null;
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
        nva nvaVar = this.P;
        if (nvaVar != null) {
            nvaVar.d();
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
                qv4 qv4Var = this.f;
                qv4Var.d = jg4.A(motionEvent.getX(findPointerIndex), this.F, f, qv4Var.d);
                qv4 qv4Var2 = this.f;
                qv4Var2.i = jg4.A(motionEvent.getY(findPointerIndex), this.G, f, qv4Var2.i);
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
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.getAnimatedDrawable().F(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        qv4 qv4Var = this.f;
        if (qv4Var != null) {
            qv4Var.g = f + this.N;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotation(f + this.N);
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
        qv4 qv4Var = this.f;
        if (qv4Var != null) {
            qv4Var.j = f;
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
        qv4 qv4Var = this.f;
        if (qv4Var != null) {
            qv4Var.g = this.L + this.N;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(x0b x0bVar) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setStarParticlesView(x0bVar);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setStarParticlesView(x0bVar);
        }
    }
}
