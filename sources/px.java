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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class px implements jh0, mz0 {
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
    public final ox c;
    public View d;
    public bz0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public oe8 w;
    public float x;
    public float y;

    public px(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        ox oxVar = new ox(this, eVar.getContext());
        this.c = oxVar;
        new e46(oxVar, true, new ah2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * w());
        this.c.invalidate();
    }

    @Override // jh0, mz0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.I1.x0.b(this);
        } else {
            m(true, new c1(this, (byte) 25));
        }
        u();
        r();
    }

    @Override // jh0, mz0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // mz0
    public final gz0 c() {
        gz0 gz0Var = new gz0();
        o oVar = this.L;
        gz0Var.E = oVar.i0.getTitle();
        gz0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        gz0Var.q = (mVar == null || !hoa.r0) ? eyb.v0(null, eyb.yl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        gz0Var.r = (mVar2 == null || !hoa.r0) ? eyb.v0(null, eyb.yl, false) : mVar2.getBackgroundColor();
        gz0Var.n = true;
        gz0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        gz0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        gz0Var.F = bitmap;
        m mVar4 = gz0Var.c;
        if (mVar4 != null) {
            gz0Var.g = mVar4.getWidth();
            gz0Var.h = gz0Var.c.getHeight();
        }
        gz0Var.i = y();
        gz0Var.D = eyb.I.o();
        return gz0Var;
    }

    @Override // mz0
    public final nz0 d() {
        return this.c;
    }

    @Override // jh0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // jh0, mz0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        tu tuVar = this.L.i0;
        if (tuVar != null) {
            v = hp2.f(tuVar.b0, v, tuVar.y);
        }
        return hp2.f(min, i, v);
    }

    @Override // jh0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (hoa.r0) {
                o oVar = this.L;
                f = hp2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = eyb.v0(null, eyb.yl, false);
            }
            if (bm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // jh0
    public final boolean h() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    @Override // mz0
    public final boolean i() {
        return this.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m41 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new m41(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // mz0
    public final boolean k(bz0 bz0Var) {
        this.e = bz0Var;
        if (bz0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new mx(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new mx(this, (byte) 2));
        this.F.addListener(new nx((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(f73.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // jh0
    public final void n(Runnable runnable) {
        this.w = (oe8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new mx(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(f73.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // jh0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            bm.w1(this.c);
            return;
        }
        tu tuVar = oVar.i0;
        if (tuVar.U) {
            tuVar.h(false);
            return;
        }
        if (tuVar.a0) {
            tuVar.k(false);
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
        ws1 ws1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof gw1) && (ws1Var = (gw1Var = (gw1) eVar).a0) != null) {
            ws1Var.V();
            gw1Var.a0.N0(true, false, true);
        }
        bz0 bz0Var = this.e;
        if (bz0Var == null) {
            ox oxVar = this.c;
            bm.E2(oxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(oxVar);
            }
        } else if (!bz0Var.e) {
            bz0Var.e = true;
            try {
                bz0Var.show();
            } catch (Exception e) {
                cg4.g(e, true);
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
        if (this.s != h()) {
            this.s = h();
            if (!(this.b.getParentLayout() instanceof ActionBarLayout)) {
                ox oxVar = this.c;
                if (oxVar.getParent() instanceof View) {
                    ((View) oxVar.getParent()).invalidate();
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

    @Override // mz0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            fx fxVar = mVar.e;
            fxVar.setSwipeOffsetY((-fxVar.f) + fxVar.e);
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
        bz0 bz0Var = this.e;
        if (bz0Var != null) {
            bz0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            bm.E2(this.c);
        }
        oe8 oe8Var = this.w;
        if (oe8Var != null) {
            oe8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // jh0
    public final boolean s() {
        ox oxVar;
        if (!this.h && !this.r && this.x > 0.5f && (oxVar = this.c) != null && oxVar.isAttachedToWindow()) {
            if (bm.X1(Utilities.l(oxVar.b0.c), oxVar.i0.y() - bm.M(20.0f), 0) < oxVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // jh0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        bz0 bz0Var = this.e;
        ox oxVar = this.c;
        bm.p3(bz0Var != null ? bz0Var.b : oxVar, f());
        bz0 bz0Var2 = this.e;
        if (bz0Var2 == null) {
            LaunchActivity.I1.H(true, true, true);
            bm.m3(oxVar, bm.B(e(eyb.v0(null, eyb.U6, false))) >= 0.721f);
            return;
        }
        int e = bz0Var2.a.e(eyb.v0(null, eyb.U6, false));
        bz0Var2.d.setColor(e);
        bz0Var2.c.invalidate();
        bm.r3(bz0Var2, e, true, null);
        bm.l3(bz0Var2, bm.B(e) >= 0.721f);
        LaunchActivity.I1.H(true, true, true);
    }

    public final int v() {
        if (!hoa.r0) {
            return eyb.v0(null, eyb.Bl, false);
        }
        o oVar = this.L;
        return hp2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int M = bm.M(16.0f);
        View view = this.d;
        return qs9.f(20.0f, y(), M + (view == null ? bm.q.y : view.getHeight()));
    }

    @Override // jh0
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

    @Override // jh0
    public final View d() {
        return this.c;
    }

    @Override // jh0
    public final void g(int i) {
    }
}
