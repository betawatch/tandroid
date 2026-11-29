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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sx implements bh0, dz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final qo a = new qo((int[]) null);
    public e b;
    public final rx c;
    public View d;
    public sy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public g88 w;
    public float x;
    public float y;

    public sx(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        rx rxVar = new rx(this, eVar.getContext());
        this.c = rxVar;
        new nz5(rxVar, true, new zf2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * w());
        this.c.invalidate();
    }

    @Override // bh0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.H1.x0.b(this);
        } else {
            m(true, new c1(this, (byte) 26));
        }
        u();
        r();
    }

    @Override // bh0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // dz0
    public final xy0 c() {
        xy0 xy0Var = new xy0();
        o oVar = this.L;
        xy0Var.E = oVar.i0.getTitle();
        xy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        xy0Var.q = (mVar == null || !rha.s0) ? brb.w0(null, brb.Gl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        xy0Var.r = (mVar2 == null || !rha.s0) ? brb.w0(null, brb.Gl, false) : mVar2.getBackgroundColor();
        xy0Var.n = true;
        xy0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        xy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        xy0Var.F = bitmap;
        m mVar4 = xy0Var.c;
        if (mVar4 != null) {
            xy0Var.g = mVar4.getWidth();
            xy0Var.h = xy0Var.c.getHeight();
        }
        xy0Var.i = x();
        xy0Var.D = brb.I.o();
        return xy0Var;
    }

    @Override // dz0
    public final ez0 d() {
        return this.c;
    }

    @Override // bh0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // bh0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        wu wuVar = this.L.i0;
        if (wuVar != null) {
            v = co2.f(wuVar.b0, v, wuVar.y);
        }
        return co2.f(min, i, v);
    }

    @Override // bh0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (rha.s0) {
                o oVar = this.L;
                f = co2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = brb.w0(null, brb.Gl, false);
            }
            if (hm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // dz0
    public final boolean h() {
        return this.f;
    }

    @Override // bh0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d41 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new d41(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // dz0
    public final boolean k(sy0 sy0Var) {
        this.e = sy0Var;
        if (sy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new px(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new px(this, (byte) 2));
        this.F.addListener(new qx((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(r53.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // bh0
    public final void n(Runnable runnable) {
        this.w = (g88) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new px(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 15));
        this.E.setInterpolator(r53.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // bh0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            hm.t1(this.c);
            return;
        }
        wu wuVar = oVar.i0;
        if (wuVar.U) {
            wuVar.h(false);
            return;
        }
        if (wuVar.a0) {
            wuVar.k(false);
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
        zv1 zv1Var;
        ns1 ns1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof zv1) && (ns1Var = (zv1Var = (zv1) eVar).a0) != null) {
            ns1Var.U();
            zv1Var.a0.O0(true, false, true);
        }
        sy0 sy0Var = this.e;
        if (sy0Var == null) {
            rx rxVar = this.c;
            hm.B2(rxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(rxVar);
            }
        } else if (!sy0Var.e) {
            sy0Var.e = true;
            try {
                sy0Var.show();
            } catch (Exception e) {
                fd4.g(e, true);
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
                rx rxVar = this.c;
                if (rxVar.getParent() instanceof View) {
                    ((View) rxVar.getParent()).invalidate();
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

    @Override // dz0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            ix ixVar = mVar.e;
            ixVar.setSwipeOffsetY((-ixVar.f) + ixVar.e);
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
        sy0 sy0Var = this.e;
        if (sy0Var != null) {
            sy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            hm.B2(this.c);
        }
        g88 g88Var = this.w;
        if (g88Var != null) {
            g88Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // bh0
    public final boolean s() {
        rx rxVar;
        if (!this.h && !this.r && this.x > 0.5f && (rxVar = this.c) != null && rxVar.isAttachedToWindow()) {
            if (hm.U1(Utilities.l(rxVar.q0.c), rxVar.x0.x() - hm.L(20.0f), 0) < rxVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // bh0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        sy0 sy0Var = this.e;
        rx rxVar = this.c;
        hm.m3(sy0Var != null ? sy0Var.b : rxVar, f());
        sy0 sy0Var2 = this.e;
        if (sy0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            hm.j3(rxVar, hm.B(e(brb.w0(null, brb.a7, false))) >= 0.721f);
            return;
        }
        int e = sy0Var2.a.e(brb.w0(null, brb.a7, false));
        sy0Var2.d.setColor(e);
        sy0Var2.c.invalidate();
        hm.o3(sy0Var2, e, true, null);
        hm.i3(sy0Var2, hm.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    public final int v() {
        if (!rha.s0) {
            return brb.w0(null, brb.Jl, false);
        }
        o oVar = this.L;
        return co2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int L = hm.L(16.0f);
        View view = this.d;
        return mk9.f(20.0f, x(), L + (view == null ? hm.q.y : view.getHeight()));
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

    @Override // bh0
    public final boolean y() {
        return this.c.isAttachedToWindow();
    }

    public final void z() {
        o oVar = this.L;
        oVar.v0[0].setLastVisible(this.K);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // bh0
    public final View d() {
        return this.c;
    }

    @Override // bh0
    public final void g(int i) {
    }
}
