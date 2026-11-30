// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sw implements ag0, ey0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final pn a = new pn((int[]) null);
    public e b;
    public final rw c;
    public View d;
    public tx0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public c98 w;
    public float x;
    public float y;

    public sw(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        rw rwVar = new rw(this, eVar.getContext());
        this.c = rwVar;
        new vz5(rwVar, true, new df2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * w());
        this.c.invalidate();
    }

    @Override // ag0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.H1.x0.b(this);
        } else {
            m(true, new c1(this, (byte) 24));
        }
        u();
        r();
    }

    @Override // ag0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // ey0
    public final yx0 c() {
        yx0 yx0Var = new yx0();
        o oVar = this.L;
        yx0Var.E = oVar.i0.getTitle();
        yx0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        yx0Var.q = (mVar == null || !qia.s0) ? xrb.w0(null, xrb.Gl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        yx0Var.r = (mVar2 == null || !qia.s0) ? xrb.w0(null, xrb.Gl, false) : mVar2.getBackgroundColor();
        yx0Var.n = true;
        yx0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        yx0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        yx0Var.F = bitmap;
        m mVar4 = yx0Var.c;
        if (mVar4 != null) {
            yx0Var.g = mVar4.getWidth();
            yx0Var.h = yx0Var.c.getHeight();
        }
        yx0Var.i = x();
        yx0Var.D = xrb.I.o();
        return yx0Var;
    }

    @Override // ey0
    public final fy0 d() {
        return this.c;
    }

    @Override // ag0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // ag0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        wt wtVar = this.L.i0;
        if (wtVar != null) {
            v = fn2.f(wtVar.b0, v, wtVar.y);
        }
        return fn2.f(min, i, v);
    }

    @Override // ag0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (qia.s0) {
                o oVar = this.L;
                f = fn2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = xrb.w0(null, xrb.Gl, false);
            }
            if (hl.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // ey0
    public final boolean h() {
        return this.f;
    }

    @Override // ag0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e31 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new e31(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // ey0
    public final boolean k(tx0 tx0Var) {
        this.e = tx0Var;
        if (tx0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new pw(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new pw(this, (byte) 2));
        this.F.addListener(new qw((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(v43.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // ag0
    public final void n(Runnable runnable) {
        this.w = (c98) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new pw(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(v43.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // ag0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            hl.u1(this.c);
            return;
        }
        wt wtVar = oVar.i0;
        if (wtVar.U) {
            wtVar.h(false);
            return;
        }
        if (wtVar.a0) {
            wtVar.k(false);
            return;
        }
        if (oVar.G()) {
            m mVar = oVar.v0[0];
            if (mVar.s) {
                if (!mVar.e() || mVar.getWebView() == null) {
                    return;
                }
                mVar.getWebView().goBack();
                return;
            }
        }
        if (oVar.e0.size() > 1) {
            oVar.D();
        } else {
            a(false);
        }
    }

    public final void q(e eVar) {
        cv1 cv1Var;
        pr1 pr1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof cv1) && (pr1Var = (cv1Var = (cv1) eVar).a0) != null) {
            pr1Var.U();
            cv1Var.a0.O0(true, false, true);
        }
        tx0 tx0Var = this.e;
        if (tx0Var == null) {
            rw rwVar = this.c;
            hl.C2(rwVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(rwVar);
            }
        } else if (!tx0Var.e) {
            tx0Var.e = true;
            try {
                tx0Var.show();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        o oVar = this.L;
        m mVar = oVar.v0[0];
        if (mVar != null && mVar.G) {
            if (mVar.getWebView() != null) {
                mVar.getWebView().onResume();
            }
            mVar.G = false;
        }
        m mVar2 = oVar.v0[1];
        if (mVar2 != null && mVar2.G) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onResume();
            }
            mVar2.G = false;
        }
        o.d1.add(oVar);
    }

    public final void r() {
        if (this.s != i()) {
            this.s = i();
            if (!(this.b.getParentLayout() instanceof ActionBarLayout)) {
                rw rwVar = this.c;
                if (rwVar.getParent() instanceof View) {
                    ((View) rwVar.getParent()).invalidate();
                    return;
                }
                return;
            }
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.b.getParentLayout();
            b bVar = actionBarLayout.s;
            if (bVar != null) {
                bVar.invalidate();
            }
            b bVar2 = actionBarLayout.x;
            if (bVar2 != null) {
                bVar2.invalidate();
            }
        }
    }

    @Override // ey0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            iw iwVar = mVar.e;
            iwVar.setSwipeOffsetY((-iwVar.f) + iwVar.e);
            mVarArr = oVar.v0;
            mVarArr[0].h = false;
        }
        m mVar2 = mVarArr[0];
        if (mVar2 != null && !mVar2.G) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onPause();
            }
            mVar2.G = true;
        }
        m mVar3 = oVar.v0[1];
        if (mVar3 != null && !mVar3.G) {
            if (mVar3.getWebView() != null) {
                mVar3.getWebView().onPause();
            }
            mVar3.G = true;
        }
        tx0 tx0Var = this.e;
        if (tx0Var != null) {
            tx0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            hl.C2(this.c);
        }
        c98 c98Var = this.w;
        if (c98Var != null) {
            c98Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // ag0
    public final boolean s() {
        rw rwVar;
        if (!this.h && !this.r && this.x > 0.5f && (rwVar = this.c) != null && rwVar.isAttachedToWindow()) {
            if (hl.V1(Utilities.l(rwVar.q0.c), rwVar.x0.x() - hl.M(20.0f), 0) < rwVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // ag0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        tx0 tx0Var = this.e;
        rw rwVar = this.c;
        hl.n3(tx0Var != null ? tx0Var.b : rwVar, f());
        tx0 tx0Var2 = this.e;
        if (tx0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            hl.k3(rwVar, hl.B(e(xrb.w0(null, xrb.a7, false))) >= 0.721f);
            return;
        }
        int e = tx0Var2.a.e(xrb.w0(null, xrb.a7, false));
        tx0Var2.d.setColor(e);
        tx0Var2.c.invalidate();
        hl.p3(tx0Var2, e, true, null);
        hl.j3(tx0Var2, hl.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    public final int v() {
        if (!qia.s0) {
            return xrb.w0(null, xrb.Jl, false);
        }
        o oVar = this.L;
        return fn2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int M = hl.M(16.0f);
        View view = this.d;
        return jl9.f(20.0f, x(), M + (view == null ? hl.q.y : view.getHeight()));
    }

    public final int x() {
        o oVar = this.L;
        int i = 0;
        m mVar = oVar.v0[0];
        float translationX = (mVar == null || mVar.getVisibility() != 0) ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth());
        float f = 1.0f - translationX;
        m mVar2 = oVar.v0[0];
        if (mVar2 != null && mVar2.getVisibility() == 0) {
            i = (int) (oVar.v0[0].getAlpha() * oVar.v0[0].getListTop() * translationX);
        }
        m mVar3 = oVar.v0[1];
        if (mVar3 == null || mVar3.getVisibility() != 0) {
            return i;
        }
        return i + ((int) (oVar.v0[1].getAlpha() * oVar.v0[1].getListTop() * f));
    }

    @Override // ag0
    public final boolean y() {
        return this.c.isAttachedToWindow();
    }

    public final void z() {
        o oVar = this.L;
        oVar.v0[0].setLastVisible(this.K);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // ag0
    public final View d() {
        return this.c;
    }

    @Override // ag0
    public final void g(int i) {
    }
}
