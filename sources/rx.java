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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rx implements uh0, a01 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final /* synthetic */ o O;
    public final ro a = new ro((int[]) null);
    public e b;
    public final qx c;
    public View d;
    public pz0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public hl8 w;
    public float x;
    public float y;

    public rx(o oVar, e eVar) {
        this.O = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        qx qxVar = new qx(this, eVar.getContext());
        this.c = qxVar;
        new k96(qxVar, true, new di2(this, (byte) 3));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // uh0
    public final void a(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        this.n = z;
        if (z) {
            LaunchActivity.L1.A0.b(this);
        } else {
            n(true, new b1(this, (byte) 25));
        }
        u();
        r();
    }

    @Override // uh0
    public final void b(boolean z) {
        this.N = z;
        o oVar = this.O;
        oVar.y0[0].setLastVisible(z);
        oVar.y0[1].setLastVisible(false);
    }

    @Override // a01
    public final uz0 c() {
        uz0 uz0Var = new uz0();
        o oVar = this.O;
        uz0Var.E = oVar.l0.getTitle();
        uz0Var.J = oVar;
        m mVar = oVar.y0[0];
        Bitmap bitmap = null;
        uz0Var.q = (mVar == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.y0[0];
        uz0Var.r = (mVar2 == null || !hwa.r0) ? j6c.v0(null, j6c.yl, false) : mVar2.getBackgroundColor();
        uz0Var.n = true;
        uz0Var.I = !this.J ? 0.0f : oVar.y0[0].getProgress();
        m mVar3 = oVar.y0[0];
        uz0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.y0[0].getWebView().getFavicon();
        }
        uz0Var.F = bitmap;
        m mVar4 = uz0Var.c;
        if (mVar4 != null) {
            uz0Var.g = mVar4.getWidth();
            uz0Var.h = uz0Var.c.getHeight();
        }
        uz0Var.i = y();
        uz0Var.D = j6c.I.o();
        return uz0Var;
    }

    @Override // a01
    public final b01 d() {
        return this.c;
    }

    @Override // uh0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // uh0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        int v = v();
        vu vuVar = this.O.l0;
        if (vuVar != null) {
            v = lq2.f(vuVar.e0, v, vuVar.y);
        }
        return lq2.f(min, i, v);
    }

    @Override // uh0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        if (this.J && min > 0.25f) {
            if (hwa.r0) {
                o oVar = this.O;
                f = lq2.f(1.0f - (oVar.y0[0].getVisibility() == 0 ? 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth()) : 0.0f), oVar.y0[0].getActionBarColor(), oVar.y0[1].getActionBarColor());
            } else {
                f = j6c.v0(null, j6c.yl, false);
            }
            if (cm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // uh0
    public final boolean h() {
        return this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h;
    }

    @Override // a01
    public final boolean i() {
        return this.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // uh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d51 j() {
        FrameLayout frameLayout;
        o oVar = this.O;
        boolean e = oVar.y0[0].e();
        m[] mVarArr = oVar.y0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.y0[0].f;
                return new d51(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.I;
        frameLayout = mVar;
    }

    @Override // a01
    public final boolean k(pz0 pz0Var) {
        this.e = pz0Var;
        if (pz0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new ox(this, (byte) 0));
        return ofFloat;
    }

    @Override // uh0
    public final void m(Runnable runnable) {
        this.w = (hl8) runnable;
    }

    public final void n(boolean z, b1 b1Var) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new ox(this, (byte) 2));
        this.I.addListener(new px((Object) this, z, (Object) b1Var, (byte) 0));
        this.I.setInterpolator(i83.h);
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
        ofFloat.addUpdateListener(new ox(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 13));
        this.H.setInterpolator(i83.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override // uh0
    public final void p() {
        o oVar = this.O;
        if (oVar.s0) {
            cm.w1(this.c);
            return;
        }
        vu vuVar = oVar.l0;
        if (vuVar.a0) {
            vuVar.h(false);
            return;
        }
        if (vuVar.d0) {
            vuVar.k(false);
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
        zw1 zw1Var;
        ot1 ot1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof zw1) && (ot1Var = (zw1Var = (zw1) eVar).d0) != null) {
            ot1Var.V();
            zw1Var.d0.Q0(true, false, true);
        }
        pz0 pz0Var = this.e;
        if (pz0Var == null) {
            qx qxVar = this.c;
            cm.E2(qxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(qxVar);
            }
        } else if (!pz0Var.e) {
            pz0Var.e = true;
            try {
                pz0Var.show();
            } catch (Exception e) {
                pj4.g(e, true);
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
                qx qxVar = this.c;
                if (qxVar.getParent() instanceof View) {
                    ((View) qxVar.getParent()).invalidate();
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

    @Override // a01
    public final void release() {
        this.r = true;
        o oVar = this.O;
        m[] mVarArr = oVar.y0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            hx hxVar = mVar.e;
            hxVar.setSwipeOffsetY((-hxVar.f) + hxVar.e);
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
        pz0 pz0Var = this.e;
        if (pz0Var != null) {
            pz0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            cm.E2(this.c);
        }
        hl8 hl8Var = this.w;
        if (hl8Var != null) {
            hl8Var.run();
            this.w = null;
        }
        o.g1.remove(oVar);
    }

    @Override // uh0
    public final boolean s() {
        qx qxVar;
        if (!this.h && !this.r && this.x > 0.5f && (qxVar = this.c) != null && qxVar.isAttachedToWindow()) {
            if (cm.X1(Utilities.l(qxVar.e0.c), qxVar.l0.y() - cm.M(20.0f), 0) < qxVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // uh0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        pz0 pz0Var = this.e;
        qx qxVar = this.c;
        cm.p3(pz0Var != null ? pz0Var.b : qxVar, f());
        pz0 pz0Var2 = this.e;
        if (pz0Var2 == null) {
            LaunchActivity.L1.G(true, true, true);
            cm.m3(qxVar, cm.B(e(j6c.v0(null, j6c.U6, false))) >= 0.721f);
            return;
        }
        int e = pz0Var2.a.e(j6c.v0(null, j6c.U6, false));
        pz0Var2.d.setColor(e);
        pz0Var2.c.invalidate();
        cm.r3(pz0Var2, e, true, null);
        cm.l3(pz0Var2, cm.B(e) >= 0.721f);
        LaunchActivity.L1.G(true, true, true);
    }

    public final int v() {
        if (!hwa.r0) {
            return j6c.v0(null, j6c.Bl, false);
        }
        o oVar = this.O;
        return lq2.f(1.0f - (oVar.y0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.y0[0].getTranslationX() / oVar.y0[0].getWidth())), oVar.y0[0].getBackgroundColor(), oVar.y0[1].getBackgroundColor());
    }

    @Override // uh0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = cm.M(16.0f);
        View view = this.d;
        return le9.g(20.0f, y(), M + (view == null ? cm.q.y : view.getHeight()));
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

    @Override // uh0
    public final View d() {
        return this.c;
    }

    @Override // uh0
    public final void g(int i) {
    }
}
