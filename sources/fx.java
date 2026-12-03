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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fx implements yg0, cz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final co a = new co((int[]) null);
    public e b;
    public final ex c;
    public View d;
    public ry0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public wa8 w;
    public float x;
    public float y;

    public fx(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        ex exVar = new ex(this, eVar.getContext());
        this.c = exVar;
        new o16(exVar, true, new kg2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // yg0, cz0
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

    @Override // yg0, cz0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // cz0
    public final wy0 c() {
        wy0 wy0Var = new wy0();
        o oVar = this.L;
        wy0Var.E = oVar.i0.getTitle();
        wy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        wy0Var.q = (mVar == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        wy0Var.r = (mVar2 == null || !mka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar2.getBackgroundColor();
        wy0Var.n = true;
        wy0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        wy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        wy0Var.F = bitmap;
        m mVar4 = wy0Var.c;
        if (mVar4 != null) {
            wy0Var.g = mVar4.getWidth();
            wy0Var.h = wy0Var.c.getHeight();
        }
        wy0Var.i = y();
        wy0Var.D = wtb.I.o();
        return wy0Var;
    }

    @Override // cz0
    public final dz0 d() {
        return this.c;
    }

    @Override // yg0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // yg0, cz0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        ju juVar = this.L.i0;
        if (juVar != null) {
            v = mo2.f(juVar.b0, v, juVar.y);
        }
        return mo2.f(min, i, v);
    }

    @Override // yg0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (mka.r0) {
                o oVar = this.L;
                f = mo2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = wtb.w0(null, wtb.Gl, false);
            }
            if (pl.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // cz0
    public final boolean h() {
        return this.f;
    }

    @Override // yg0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c41 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new c41(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // cz0
    public final boolean k(ry0 ry0Var) {
        this.e = ry0Var;
        if (ry0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new cx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new cx(this, (byte) 2));
        this.F.addListener(new dx((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(k63.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // yg0
    public final void n(Runnable runnable) {
        this.w = (wa8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new cx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(k63.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // yg0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            pl.v1(this.c);
            return;
        }
        ju juVar = oVar.i0;
        if (juVar.U) {
            juVar.h(false);
            return;
        }
        if (juVar.a0) {
            juVar.k(false);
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
        cw1 cw1Var;
        os1 os1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof cw1) && (os1Var = (cw1Var = (cw1) eVar).a0) != null) {
            os1Var.V();
            cw1Var.a0.N0(true, false, true);
        }
        ry0 ry0Var = this.e;
        if (ry0Var == null) {
            ex exVar = this.c;
            pl.D2(exVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(exVar);
            }
        } else if (!ry0Var.e) {
            ry0Var.e = true;
            try {
                ry0Var.show();
            } catch (Exception e) {
                ve4.g(e, true);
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
                ex exVar = this.c;
                if (exVar.getParent() instanceof View) {
                    ((View) exVar.getParent()).invalidate();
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

    @Override // cz0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            vw vwVar = mVar.e;
            vwVar.setSwipeOffsetY((-vwVar.f) + vwVar.e);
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
        ry0 ry0Var = this.e;
        if (ry0Var != null) {
            ry0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            pl.D2(this.c);
        }
        wa8 wa8Var = this.w;
        if (wa8Var != null) {
            wa8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // yg0
    public final boolean s() {
        ex exVar;
        if (!this.h && !this.r && this.x > 0.5f && (exVar = this.c) != null && exVar.isAttachedToWindow()) {
            if (pl.W1(Utilities.l(exVar.u0.c), exVar.B0.y() - pl.M(20.0f), 0) < exVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // yg0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        ry0 ry0Var = this.e;
        ex exVar = this.c;
        pl.o3(ry0Var != null ? ry0Var.b : exVar, f());
        ry0 ry0Var2 = this.e;
        if (ry0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            pl.l3(exVar, pl.B(e(wtb.w0(null, wtb.a7, false))) >= 0.721f);
            return;
        }
        int e = ry0Var2.a.e(wtb.w0(null, wtb.a7, false));
        ry0Var2.d.setColor(e);
        ry0Var2.c.invalidate();
        pl.q3(ry0Var2, e, true, null);
        pl.k3(ry0Var2, pl.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    public final int v() {
        if (!mka.r0) {
            return wtb.w0(null, wtb.Jl, false);
        }
        o oVar = this.L;
        return mo2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    @Override // yg0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = pl.M(16.0f);
        View view = this.d;
        return ep9.f(20.0f, y(), M + (view == null ? pl.q.y : view.getHeight()));
    }

    public final int y() {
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

    public final void z() {
        o oVar = this.L;
        oVar.v0[0].setLastVisible(this.K);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // yg0
    public final View d() {
        return this.c;
    }

    @Override // yg0
    public final void g(int i) {
    }
}
