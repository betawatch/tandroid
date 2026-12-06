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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kx implements dh0, hz0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final io a = new io((int[]) null);
    public e b;
    public final jx c;
    public View d;
    public wy0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public nc8 w;
    public float x;
    public float y;

    public kx(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        jx jxVar = new jx(this, eVar.getContext());
        this.c = jxVar;
        new c26(jxVar, true, new og2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * w());
        this.c.invalidate();
    }

    @Override // dh0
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
        s();
        r();
    }

    @Override // dh0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // hz0
    public final bz0 c() {
        bz0 bz0Var = new bz0();
        o oVar = this.L;
        bz0Var.E = oVar.i0.getTitle();
        bz0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        bz0Var.q = (mVar == null || !fma.r0) ? svb.x0(null, svb.El, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        bz0Var.r = (mVar2 == null || !fma.r0) ? svb.x0(null, svb.El, false) : mVar2.getBackgroundColor();
        bz0Var.n = true;
        bz0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        bz0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        bz0Var.F = bitmap;
        m mVar4 = bz0Var.c;
        if (mVar4 != null) {
            bz0Var.g = mVar4.getWidth();
            bz0Var.h = bz0Var.c.getHeight();
        }
        bz0Var.i = y();
        bz0Var.D = svb.I.o();
        return bz0Var;
    }

    @Override // hz0
    public final iz0 d() {
        return this.c;
    }

    @Override // dh0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // dh0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        ou ouVar = this.L.i0;
        if (ouVar != null) {
            v = qo2.f(ouVar.b0, v, ouVar.y);
        }
        return qo2.f(min, i, v);
    }

    @Override // dh0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (fma.r0) {
                o oVar = this.L;
                f = qo2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = svb.x0(null, svb.El, false);
            }
            if (ul.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // hz0
    public final boolean h() {
        return this.f;
    }

    @Override // dh0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // dh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h41 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new h41(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // hz0
    public final boolean k(wy0 wy0Var) {
        this.e = wy0Var;
        if (wy0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new hx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new hx(this, (byte) 2));
        this.F.addListener(new ix((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(n63.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // dh0
    public final void n(Runnable runnable) {
        this.w = (nc8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new hx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(n63.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // dh0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            ul.v1(this.c);
            return;
        }
        ou ouVar = oVar.i0;
        if (ouVar.U) {
            ouVar.h(false);
            return;
        }
        if (ouVar.a0) {
            ouVar.k(false);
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
        gw1 gw1Var;
        ts1 ts1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof gw1) && (ts1Var = (gw1Var = (gw1) eVar).a0) != null) {
            ts1Var.V();
            gw1Var.a0.N0(true, false, true);
        }
        wy0 wy0Var = this.e;
        if (wy0Var == null) {
            jx jxVar = this.c;
            ul.D2(jxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(jxVar);
            }
        } else if (!wy0Var.e) {
            wy0Var.e = true;
            try {
                wy0Var.show();
            } catch (Exception e) {
                if4.g(e, true);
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
                jx jxVar = this.c;
                if (jxVar.getParent() instanceof View) {
                    ((View) jxVar.getParent()).invalidate();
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

    @Override // hz0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            ax axVar = mVar.e;
            axVar.setSwipeOffsetY((-axVar.f) + axVar.e);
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
        wy0 wy0Var = this.e;
        if (wy0Var != null) {
            wy0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            ul.D2(this.c);
        }
        nc8 nc8Var = this.w;
        if (nc8Var != null) {
            nc8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    public final void s() {
        wy0 wy0Var = this.e;
        jx jxVar = this.c;
        ul.o3(wy0Var != null ? wy0Var.b : jxVar, f());
        wy0 wy0Var2 = this.e;
        if (wy0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            ul.l3(jxVar, ul.B(e(svb.x0(null, svb.a7, false))) >= 0.721f);
            return;
        }
        int e = wy0Var2.a.e(svb.x0(null, svb.a7, false));
        wy0Var2.d.setColor(e);
        wy0Var2.c.invalidate();
        ul.q3(wy0Var2, e, true, null);
        ul.k3(wy0Var2, ul.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    @Override // dh0
    public final boolean t() {
        jx jxVar;
        if (!this.h && !this.r && this.x > 0.5f && (jxVar = this.c) != null && jxVar.isAttachedToWindow()) {
            if (ul.W1(Utilities.l(jxVar.a0.c), jxVar.h0.y() - ul.M(20.0f), 0) < jxVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // dh0
    public final boolean u(Dialog dialog) {
        return false;
    }

    public final int v() {
        if (!fma.r0) {
            return svb.x0(null, svb.Hl, false);
        }
        o oVar = this.L;
        return qo2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int M = ul.M(16.0f);
        View view = this.d;
        return to9.f(20.0f, y(), M + (view == null ? ul.q.y : view.getHeight()));
    }

    @Override // dh0
    public final boolean x() {
        return this.c.isAttachedToWindow();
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

    @Override // dh0
    public final View d() {
        return this.c;
    }

    @Override // dh0
    public final void g(int i) {
    }
}
