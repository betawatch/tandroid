// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m0g {
    public final ViewGroup a;
    public final View b;
    public final f12 c;
    public final x0g d;
    public final ku1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final j0g h;
    public final x0g i;
    public final d3g j = new d3g();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public pf2 p;
    public final k0g q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final i0g x;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [i0g, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [i0g] */
    public m0g(ViewGroup viewGroup, View view, x0g x0gVar, ku1 ku1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, f12 f12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        final byte b = 0;
        ?? r1 = new Runnable(this) { // from class: i0g
            public final /* synthetic */ m0g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                m0g m0gVar = this.b;
                switch (b2) {
                    case 0:
                        x0g x0gVar2 = m0gVar.d;
                        float f = m0gVar.l;
                        ViewGroup viewGroup2 = m0gVar.a;
                        k0g k0gVar = m0gVar.q;
                        AnimatorSet animatorSet2 = m0gVar.m;
                        x0g x0gVar3 = m0gVar.i;
                        RectF rectF = m0gVar.o;
                        RectF rectF2 = m0gVar.n;
                        if (!m0gVar.v && !m0gVar.u) {
                            m0gVar.e();
                            m0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pf2 W6 = m0gVar.e.W6(m0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                pf2 pf2Var = m0gVar.p;
                                if (pf2Var != W6) {
                                    if (pf2Var != null) {
                                        pf2Var.H0.q(false);
                                    }
                                    m0gVar.p = W6;
                                } else {
                                    W6 = pf2Var;
                                }
                                ayf ayfVar = W6.H0.m;
                                if (m0gVar.t && k0gVar.n && ayfVar != null && ayfVar.n && ayfVar.getWidth() > 0 && !m0gVar.p.isLayoutRequested()) {
                                    rectF.set(m0gVar.c(ayfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        m0gVar.u = true;
                                        m0gVar.p.H0.q(true);
                                        x0gVar3.c(x0gVar2);
                                        x0gVar3.setAlpha(f);
                                        x0gVar2.setAlpha(0.0f);
                                        m0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - m0gVar.w <= 700 && !m0gVar.s && viewGroup2.isAttachedToWindow()) {
                                m0gVar.h.postOnAnimation(m0gVar.x);
                                break;
                            } else {
                                m0gVar.u = true;
                                x0gVar3.setAlpha(0.0f);
                                k0gVar.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        m0gVar.d();
                        break;
                    default:
                        m0gVar.t = true;
                        break;
                }
            }
        };
        this.x = r1;
        this.c = f12Var;
        this.a = viewGroup;
        this.b = view;
        this.d = x0gVar;
        this.l = x0gVar.getAlpha();
        this.e = ku1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = n3g.a(x0gVar, viewGroup);
        this.n = a;
        e();
        j0g j0gVar = new j0g(this, viewGroup.getContext());
        this.h = j0gVar;
        j0gVar.setClipChildren(false);
        j0gVar.setClipToPadding(false);
        final byte b2 = 1;
        j0gVar.setClickable(true);
        x0g x0gVar2 = new x0g(60, viewGroup.getContext(), true);
        this.i = x0gVar2;
        x0gVar2.setContinuousRotation(540.0f);
        x0gVar2.c(x0gVar);
        x0gVar2.setAlpha(0.0f);
        j0gVar.addView(x0gVar2, f2i.e(60, 60, 51));
        k0g k0gVar = new k0g(this, viewGroup.getContext(), new Runnable(this) { // from class: i0g
            public final /* synthetic */ m0g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                m0g m0gVar = this.b;
                switch (b22) {
                    case 0:
                        x0g x0gVar22 = m0gVar.d;
                        float f = m0gVar.l;
                        ViewGroup viewGroup2 = m0gVar.a;
                        k0g k0gVar2 = m0gVar.q;
                        AnimatorSet animatorSet2 = m0gVar.m;
                        x0g x0gVar3 = m0gVar.i;
                        RectF rectF = m0gVar.o;
                        RectF rectF2 = m0gVar.n;
                        if (!m0gVar.v && !m0gVar.u) {
                            m0gVar.e();
                            m0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pf2 W6 = m0gVar.e.W6(m0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                pf2 pf2Var = m0gVar.p;
                                if (pf2Var != W6) {
                                    if (pf2Var != null) {
                                        pf2Var.H0.q(false);
                                    }
                                    m0gVar.p = W6;
                                } else {
                                    W6 = pf2Var;
                                }
                                ayf ayfVar = W6.H0.m;
                                if (m0gVar.t && k0gVar2.n && ayfVar != null && ayfVar.n && ayfVar.getWidth() > 0 && !m0gVar.p.isLayoutRequested()) {
                                    rectF.set(m0gVar.c(ayfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        m0gVar.u = true;
                                        m0gVar.p.H0.q(true);
                                        x0gVar3.c(x0gVar22);
                                        x0gVar3.setAlpha(f);
                                        x0gVar22.setAlpha(0.0f);
                                        m0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - m0gVar.w <= 700 && !m0gVar.s && viewGroup2.isAttachedToWindow()) {
                                m0gVar.h.postOnAnimation(m0gVar.x);
                                break;
                            } else {
                                m0gVar.u = true;
                                x0gVar3.setAlpha(0.0f);
                                k0gVar2.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        m0gVar.d();
                        break;
                    default:
                        m0gVar.t = true;
                        break;
                }
            }
        });
        this.q = k0gVar;
        k0gVar.setAlpha(0.001f);
        k0gVar.setPaused(false);
        j0gVar.addView(k0gVar, f2i.e(60, 60, 51));
        viewGroup.addView(j0gVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        final byte b3 = 2;
        x0gVar2.l(new Runnable(this) { // from class: i0g
            public final /* synthetic */ m0g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                m0g m0gVar = this.b;
                switch (b22) {
                    case 0:
                        x0g x0gVar22 = m0gVar.d;
                        float f = m0gVar.l;
                        ViewGroup viewGroup2 = m0gVar.a;
                        k0g k0gVar2 = m0gVar.q;
                        AnimatorSet animatorSet2 = m0gVar.m;
                        x0g x0gVar3 = m0gVar.i;
                        RectF rectF = m0gVar.o;
                        RectF rectF2 = m0gVar.n;
                        if (!m0gVar.v && !m0gVar.u) {
                            m0gVar.e();
                            m0gVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            pf2 W6 = m0gVar.e.W6(m0gVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                pf2 pf2Var = m0gVar.p;
                                if (pf2Var != W6) {
                                    if (pf2Var != null) {
                                        pf2Var.H0.q(false);
                                    }
                                    m0gVar.p = W6;
                                } else {
                                    W6 = pf2Var;
                                }
                                ayf ayfVar = W6.H0.m;
                                if (m0gVar.t && k0gVar2.n && ayfVar != null && ayfVar.n && ayfVar.getWidth() > 0 && !m0gVar.p.isLayoutRequested()) {
                                    rectF.set(m0gVar.c(ayfVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        m0gVar.u = true;
                                        m0gVar.p.H0.q(true);
                                        x0gVar3.c(x0gVar22);
                                        x0gVar3.setAlpha(f);
                                        x0gVar22.setAlpha(0.0f);
                                        m0gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - m0gVar.w <= 700 && !m0gVar.s && viewGroup2.isAttachedToWindow()) {
                                m0gVar.h.postOnAnimation(m0gVar.x);
                                break;
                            } else {
                                m0gVar.u = true;
                                x0gVar3.setAlpha(0.0f);
                                k0gVar2.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        m0gVar.d();
                        break;
                    default:
                        m0gVar.t = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new w5b(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new l0g(this, f12Var, x0gVar));
        j0gVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        byte b = 1;
        this.v = true;
        i0g i0gVar = this.x;
        j0g j0gVar = this.h;
        j0gVar.removeCallbacks(i0gVar);
        x0g x0gVar = this.i;
        x0gVar.l(null);
        pf2 pf2Var = this.p;
        if (pf2Var != null) {
            pf2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pm.M(150.0f))) * 2.0f) / 0.6f) / pm.p;
                    byf byfVar = this.p.H0;
                    byfVar.t();
                    eoa eoaVar = new eoa(new jl4(0.0f));
                    byfVar.b0 = eoaVar;
                    foa foaVar = new foa(0.0f);
                    foaVar.a(0.65f);
                    foaVar.b(200.0f);
                    eoaVar.m = foaVar;
                    byfVar.b0.f(0.001f);
                    byfVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    byfVar.b0.b(new vxf(byfVar, b));
                    byfVar.b0.h();
                }
            }
        }
        k0g k0gVar = this.q;
        k0gVar.setPaused(true);
        j0gVar.removeView(k0gVar);
        x0gVar.setPaused(true);
        j0gVar.removeView(x0gVar);
        j0gVar.setClickable(false);
        this.d.setAlpha(this.l);
        f12 f12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (f12Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            f12Var.V0(1.0f);
            if (z && this.j.d()) {
                ku1 ku1Var = this.e;
                if (ku1Var.getParentLayout() != null) {
                    ViewGroup view = ku1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(j0gVar);
                        j0gVar.setTranslationX(r4[0] - r1[0]);
                        j0gVar.setTranslationY(r4[1] - r1[1]);
                        view.addView(j0gVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pm.i3(new nsf(this, viewGroup, (byte) 23), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = pm.M(60.0f);
        j0g j0gVar = this.h;
        float f4 = M / 2.0f;
        x0g x0gVar = this.i;
        x0gVar.setTranslationX((f - j0gVar.getLeft()) - f4);
        x0gVar.setTranslationY((f2 - j0gVar.getTop()) - f4);
        float f5 = f3 / M;
        x0gVar.setScaleX(f5);
        x0gVar.setScaleY(f5);
        float translationX = x0gVar.getTranslationX();
        k0g k0gVar = this.q;
        k0gVar.setTranslationX(translationX);
        k0gVar.setTranslationY(x0gVar.getTranslationY());
        k0gVar.setScaleX(f5);
        k0gVar.setScaleY(f5);
    }

    public final RectF c(ayf ayfVar) {
        f12 f12Var = this.c;
        ViewGroup viewGroup = this.a;
        if (f12Var == null) {
            return n3g.a(ayfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) ayfVar.getRootView();
        RectF a = n3g.a(ayfVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        k0g k0gVar = this.q;
        if (k0gVar == null) {
            return;
        }
        x0g x0gVar = this.i;
        float flightYaw = x0gVar.getFlightYaw();
        float flightPitch = x0gVar.getFlightPitch();
        if (this.p != null) {
            float j = sr2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float A = dja.A(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * A;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * A;
        }
        k0gVar.r = flightYaw;
        k0gVar.s = flightPitch;
        k0gVar.w = true;
        k0gVar.x = true;
    }

    public final void e() {
        x0g x0gVar = this.d;
        if (x0gVar.isAttachedToWindow()) {
            View rootView = x0gVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                f12 f12Var = this.c;
                RectF rectF = this.n;
                if (f12Var == null) {
                    n3g.f(x0gVar, this.b, viewGroup, rectF);
                } else {
                    rectF.set(n3g.a(x0gVar, viewGroup));
                    rectF.offset(0.0f, -f12Var.H1);
                }
            }
        }
    }
}
