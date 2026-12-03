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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ex implements xg0, bz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final bo a = new bo((int[]) null);
    public e b;
    public final dx c;
    public View d;
    public qy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public va8 w;
    public float x;
    public float y;

    public ex(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        dx dxVar = new dx(this, eVar.getContext());
        this.c = dxVar;
        new m16(dxVar, true, new jg2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // xg0, bz0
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

    @Override // xg0, bz0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // bz0
    public final vy0 c() {
        vy0 vy0Var = new vy0();
        o oVar = this.L;
        vy0Var.E = oVar.i0.getTitle();
        vy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        vy0Var.q = (mVar == null || !lka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        vy0Var.r = (mVar2 == null || !lka.r0) ? wtb.w0(null, wtb.Gl, false) : mVar2.getBackgroundColor();
        vy0Var.n = true;
        vy0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        vy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        vy0Var.F = bitmap;
        m mVar4 = vy0Var.c;
        if (mVar4 != null) {
            vy0Var.g = mVar4.getWidth();
            vy0Var.h = vy0Var.c.getHeight();
        }
        vy0Var.i = y();
        vy0Var.D = wtb.I.o();
        return vy0Var;
    }

    @Override // bz0
    public final cz0 d() {
        return this.c;
    }

    @Override // xg0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // xg0, bz0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        iu iuVar = this.L.i0;
        if (iuVar != null) {
            v = lo2.f(iuVar.b0, v, iuVar.y);
        }
        return lo2.f(min, i, v);
    }

    @Override // xg0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (lka.r0) {
                o oVar = this.L;
                f = lo2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = wtb.w0(null, wtb.Gl, false);
            }
            if (ol.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // bz0
    public final boolean h() {
        return this.f;
    }

    @Override // xg0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b41 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new b41(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // bz0
    public final boolean k(qy0 qy0Var) {
        this.e = qy0Var;
        if (qy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new bx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new bx(this, (byte) 2));
        this.F.addListener(new cx((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(j63.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // xg0
    public final void n(Runnable runnable) {
        this.w = (va8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new bx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(j63.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // xg0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            ol.u1(this.c);
            return;
        }
        iu iuVar = oVar.i0;
        if (iuVar.U) {
            iuVar.h(false);
            return;
        }
        if (iuVar.a0) {
            iuVar.k(false);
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
        bw1 bw1Var;
        ns1 ns1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof bw1) && (ns1Var = (bw1Var = (bw1) eVar).a0) != null) {
            ns1Var.V();
            bw1Var.a0.O0(true, false, true);
        }
        qy0 qy0Var = this.e;
        if (qy0Var == null) {
            dx dxVar = this.c;
            ol.C2(dxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(dxVar);
            }
        } else if (!qy0Var.e) {
            qy0Var.e = true;
            try {
                qy0Var.show();
            } catch (Exception e) {
                ue4.g(e, true);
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
                dx dxVar = this.c;
                if (dxVar.getParent() instanceof View) {
                    ((View) dxVar.getParent()).invalidate();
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

    @Override // bz0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            uw uwVar = mVar.e;
            uwVar.setSwipeOffsetY((-uwVar.f) + uwVar.e);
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
        qy0 qy0Var = this.e;
        if (qy0Var != null) {
            qy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            ol.C2(this.c);
        }
        va8 va8Var = this.w;
        if (va8Var != null) {
            va8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // xg0
    public final boolean s() {
        dx dxVar;
        if (!this.h && !this.r && this.x > 0.5f && (dxVar = this.c) != null && dxVar.isAttachedToWindow()) {
            if (ol.V1(Utilities.l(dxVar.u0.c), dxVar.B0.y() - ol.M(20.0f), 0) < dxVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // xg0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        qy0 qy0Var = this.e;
        dx dxVar = this.c;
        ol.n3(qy0Var != null ? qy0Var.b : dxVar, f());
        qy0 qy0Var2 = this.e;
        if (qy0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            ol.k3(dxVar, ol.B(e(wtb.w0(null, wtb.a7, false))) >= 0.721f);
            return;
        }
        int e = qy0Var2.a.e(wtb.w0(null, wtb.a7, false));
        qy0Var2.d.setColor(e);
        qy0Var2.c.invalidate();
        ol.p3(qy0Var2, e, true, null);
        ol.j3(qy0Var2, ol.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    public final int v() {
        if (!lka.r0) {
            return wtb.w0(null, wtb.Jl, false);
        }
        o oVar = this.L;
        return lo2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    @Override // xg0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = ol.M(16.0f);
        View view = this.d;
        return cn9.f(20.0f, y(), M + (view == null ? ol.q.y : view.getHeight()));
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

    @Override // xg0
    public final View d() {
        return this.c;
    }

    @Override // xg0
    public final void g(int i) {
    }
}
