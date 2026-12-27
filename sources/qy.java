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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qy implements si0, u01 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final /* synthetic */ o O;
    public final pp a = new pp((int[]) null);
    public e b;
    public final py c;
    public View d;
    public i01 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public pl8 w;
    public float x;
    public float y;

    public qy(o oVar, e eVar) {
        this.O = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        py pyVar = new py(this, eVar.getContext());
        this.c = pyVar;
        new ia6(pyVar, true, new xi2(this, (byte) 3));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // si0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.N1.A0.b(this);
        } else {
            n(true, new b1(this, (byte) 27));
        }
        u();
        r();
    }

    @Override // si0
    public final void b(boolean z) {
        this.N = z;
        o oVar = this.O;
        oVar.y0[0].setLastVisible(z);
        oVar.y0[1].setLastVisible(false);
    }

    @Override // u01
    public final o01 c() {
        o01 o01Var = new o01();
        o oVar = this.O;
        o01Var.E = oVar.l0.getTitle();
        o01Var.J = oVar;
        m mVar = oVar.y0[0];
        Bitmap bitmap = null;
        o01Var.q = (mVar == null || !pwa.q0) ? fqd.v0(null, fqd.yl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.y0[0];
        o01Var.r = (mVar2 == null || !pwa.q0) ? fqd.v0(null, fqd.yl, false) : mVar2.getBackgroundColor();
        o01Var.n = true;
        o01Var.I = !this.J ? 0.0f : oVar.y0[0].getProgress();
        m mVar3 = oVar.y0[0];
        o01Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.y0[0].getWebView().getFavicon();
        }
        o01Var.F = bitmap;
        m mVar4 = o01Var.c;
        if (mVar4 != null) {
            o01Var.g = mVar4.getWidth();
            o01Var.h = o01Var.c.getHeight();
        }
        o01Var.i = y();
        o01Var.D = fqd.I.o();
        return o01Var;
    }

    @Override // u01
    public final v01 d() {
        return this.c;
    }

    @Override // si0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // si0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        int v = v();
        tv tvVar = this.O.l0;
        if (tvVar != null) {
            v = fr2.f(tvVar.e0, v, tvVar.y);
        }
        return fr2.f(min, i, v);
    }

    @Override // si0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        if (this.J && min > 0.25f) {
            if (pwa.q0) {
                o oVar = this.O;
                f = fr2.f(1.0f - (oVar.y0[0].getVisibility() == 0 ? 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth()) : 0.0f), oVar.y0[0].getActionBarColor(), oVar.y0[1].getActionBarColor());
            } else {
                f = fqd.v0(null, fqd.yl, false);
            }
            if (an.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // si0
    public final boolean h() {
        return this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h;
    }

    @Override // u01
    public final boolean i() {
        return this.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // si0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w51 j() {
        FrameLayout frameLayout;
        o oVar = this.O;
        boolean e = oVar.y0[0].e();
        m[] mVarArr = oVar.y0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.y0[0].f;
                return new w51(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.I;
        frameLayout = mVar;
    }

    @Override // u01
    public final boolean k(i01 i01Var) {
        this.e = i01Var;
        if (i01Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new ny(this, (byte) 0));
        return ofFloat;
    }

    @Override // si0
    public final void m(Runnable runnable) {
        this.w = (pl8) runnable;
    }

    public final void n(boolean z, b1 b1Var) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new ny(this, (byte) 2));
        this.I.addListener(new oy((Object) this, z, (Object) b1Var, (byte) 0));
        this.I.setInterpolator(c93.h);
        this.I.setDuration(250L);
        this.I.start();
    }

    public final void o() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new ny(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 15));
        this.H.setInterpolator(c93.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override // si0
    public final void p() {
        o oVar = this.O;
        if (oVar.s0) {
            an.x1(this.c);
            return;
        }
        tv tvVar = oVar.l0;
        if (tvVar.a0) {
            tvVar.h(false);
            return;
        }
        if (tvVar.d0) {
            tvVar.k(false);
            return;
        }
        if (oVar.G()) {
            m mVar = oVar.y0[0];
            if (mVar.s) {
                if (!mVar.e() || mVar.getWebView() == null) {
                    return;
                }
                mVar.getWebView().goBack();
                return;
            }
        }
        if (oVar.h0.size() > 1) {
            oVar.D();
        } else {
            a(false);
        }
    }

    public final void q(e eVar) {
        qx1 qx1Var;
        du1 du1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof qx1) && (du1Var = (qx1Var = (qx1) eVar).e0) != null) {
            du1Var.W();
            qx1Var.e0.R0(true, false, true);
        }
        i01 i01Var = this.e;
        if (i01Var == null) {
            py pyVar = this.c;
            an.F2(pyVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(pyVar);
            }
        } else if (!i01Var.e) {
            i01Var.e = true;
            try {
                i01Var.show();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        o oVar = this.O;
        m mVar = oVar.y0[0];
        if (mVar != null && mVar.J) {
            if (mVar.getWebView() != null) {
                mVar.getWebView().onResume();
            }
            mVar.J = false;
        }
        m mVar2 = oVar.y0[1];
        if (mVar2 != null && mVar2.J) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onResume();
            }
            mVar2.J = false;
        }
        o.g1.add(oVar);
    }

    public final void r() {
        if (this.s != h()) {
            this.s = h();
            if (!(this.b.getParentLayout() instanceof ActionBarLayout)) {
                py pyVar = this.c;
                if (pyVar.getParent() instanceof View) {
                    ((View) pyVar.getParent()).invalidate();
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

    @Override // u01
    public final void release() {
        this.r = true;
        o oVar = this.O;
        m[] mVarArr = oVar.y0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            gy gyVar = mVar.e;
            gyVar.setSwipeOffsetY((-gyVar.f) + gyVar.e);
            mVarArr = oVar.y0;
            mVarArr[0].h = false;
        }
        m mVar2 = mVarArr[0];
        if (mVar2 != null && !mVar2.J) {
            if (mVar2.getWebView() != null) {
                mVar2.getWebView().onPause();
            }
            mVar2.J = true;
        }
        m mVar3 = oVar.y0[1];
        if (mVar3 != null && !mVar3.J) {
            if (mVar3.getWebView() != null) {
                mVar3.getWebView().onPause();
            }
            mVar3.J = true;
        }
        i01 i01Var = this.e;
        if (i01Var != null) {
            i01Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            an.F2(this.c);
        }
        pl8 pl8Var = this.w;
        if (pl8Var != null) {
            pl8Var.run();
            this.w = null;
        }
        o.g1.remove(oVar);
    }

    @Override // si0
    public final boolean s() {
        py pyVar;
        if (!this.h && !this.r && this.x > 0.5f && (pyVar = this.c) != null && pyVar.isAttachedToWindow()) {
            if (an.Y1(Utilities.l(pyVar.e0.c), pyVar.l0.y() - an.M(20.0f), 0) < pyVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // si0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        i01 i01Var = this.e;
        py pyVar = this.c;
        an.r3(i01Var != null ? i01Var.b : pyVar, f());
        i01 i01Var2 = this.e;
        if (i01Var2 == null) {
            LaunchActivity.N1.H(true, true, true);
            an.o3(pyVar, an.B(e(fqd.v0(null, fqd.U6, false))) >= 0.721f);
            return;
        }
        int e = i01Var2.a.e(fqd.v0(null, fqd.U6, false));
        i01Var2.d.setColor(e);
        i01Var2.c.invalidate();
        an.t3(i01Var2, e, true, null);
        an.n3(i01Var2, an.B(e) >= 0.721f);
        LaunchActivity.N1.H(true, true, true);
    }

    public final int v() {
        if (!pwa.q0) {
            return fqd.v0(null, fqd.Bl, false);
        }
        o oVar = this.O;
        return fr2.f(1.0f - (oVar.y0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth())), oVar.y0[0].getBackgroundColor(), oVar.y0[1].getBackgroundColor());
    }

    @Override // si0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = an.M(16.0f);
        View view = this.d;
        return dd9.f(20.0f, y(), M + (view == null ? an.q.y : view.getHeight()));
    }

    public final int y() {
        o oVar = this.O;
        int i = 0;
        m mVar = oVar.y0[0];
        float translationX = (mVar == null || mVar.getVisibility() != 0) ? 0.0f : 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth());
        float f = 1.0f - translationX;
        m mVar2 = oVar.y0[0];
        if (mVar2 != null && mVar2.getVisibility() == 0) {
            i = (int) (oVar.y0[0].getAlpha() * oVar.y0[0].getListTop() * translationX);
        }
        m mVar3 = oVar.y0[1];
        if (mVar3 == null || mVar3.getVisibility() != 0) {
            return i;
        }
        return i + ((int) (oVar.y0[1].getAlpha() * oVar.y0[1].getListTop() * f));
    }

    public final void z() {
        o oVar = this.O;
        oVar.y0[0].setLastVisible(this.N);
        oVar.y0[1].setLastVisible(false);
    }

    @Override // si0
    public final View d() {
        return this.c;
    }

    @Override // si0
    public final void g(int i) {
    }
}
