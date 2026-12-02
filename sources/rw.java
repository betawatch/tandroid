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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rw implements kg0, py0 {
    public ValueAnimator E;
    public ValueAnimator F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float J;
    public boolean K;
    public final /* synthetic */ o L;
    public final on a = new on((int[]) null);
    public e b;
    public final qw c;
    public View d;
    public ey0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ga8 w;
    public float x;
    public float y;

    public rw(o oVar, e eVar) {
        this.L = oVar;
        this.b = eVar;
        eVar.getResourceProvider();
        qw qwVar = new qw(this, eVar.getContext());
        this.c = qwVar;
        new s06(qwVar, true, new wf2(this, (byte) 4));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * w());
        this.c.invalidate();
    }

    @Override // kg0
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

    @Override // kg0
    public final void b(boolean z) {
        this.K = z;
        o oVar = this.L;
        oVar.v0[0].setLastVisible(z);
        oVar.v0[1].setLastVisible(false);
    }

    @Override // py0
    public final jy0 c() {
        jy0 jy0Var = new jy0();
        o oVar = this.L;
        jy0Var.E = oVar.i0.getTitle();
        jy0Var.J = oVar;
        m mVar = oVar.v0[0];
        Bitmap bitmap = null;
        jy0Var.q = (mVar == null || !wja.s0) ? etb.w0(null, etb.Gl, false) : mVar.getActionBarColor();
        m mVar2 = oVar.v0[0];
        jy0Var.r = (mVar2 == null || !wja.s0) ? etb.w0(null, etb.Gl, false) : mVar2.getBackgroundColor();
        jy0Var.n = true;
        jy0Var.I = !this.G ? 0.0f : oVar.v0[0].getProgress();
        m mVar3 = oVar.v0[0];
        jy0Var.c = mVar3;
        if (mVar3 != null && mVar3.getWebView() != null) {
            bitmap = oVar.v0[0].getWebView().getFavicon();
        }
        jy0Var.F = bitmap;
        m mVar4 = jy0Var.c;
        if (mVar4 != null) {
            jy0Var.g = mVar4.getWidth();
            jy0Var.h = jy0Var.c.getHeight();
        }
        jy0Var.i = y();
        jy0Var.D = etb.I.o();
        return jy0Var;
    }

    @Override // py0
    public final qy0 d() {
        return this.c;
    }

    @Override // kg0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // kg0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.J);
        int v = v();
        vt vtVar = this.L.i0;
        if (vtVar != null) {
            v = yn2.f(vtVar.b0, v, vtVar.y);
        }
        return yn2.f(min, i, v);
    }

    @Override // kg0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.J) * Math.min(this.x, 1.0f - this.y);
        if (this.G && min > 0.25f) {
            if (wja.s0) {
                o oVar = this.L;
                f = yn2.f(1.0f - (oVar.v0[0].getVisibility() == 0 ? 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth()) : 0.0f), oVar.v0[0].getActionBarColor(), oVar.v0[1].getActionBarColor());
            } else {
                f = etb.w0(null, etb.Gl, false);
            }
            if (gl.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // py0
    public final boolean h() {
        return this.f;
    }

    @Override // kg0
    public final boolean i() {
        return this.H && this.y <= 0.0f && this.x >= 1.0f && this.J <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // kg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p31 j() {
        FrameLayout frameLayout;
        o oVar = this.L;
        boolean e = oVar.v0[0].e();
        m[] mVarArr = oVar.v0;
        if (e) {
            if (mVarArr[0].getWebView() != null) {
                frameLayout = oVar.v0[0].f;
                return new p31(frameLayout, null);
            }
            return null;
        }
        m mVar = mVarArr[0];
        TLRPC.WebPage webPage = mVar.c.F;
        frameLayout = mVar;
    }

    @Override // py0
    public final boolean k(ey0 ey0Var) {
        this.e = ey0Var;
        if (ey0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        ofFloat.addUpdateListener(new ow(this, (byte) 0));
        return ofFloat;
    }

    public final void m(boolean z, c1 c1Var) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new ow(this, (byte) 2));
        this.F.addListener(new pw((Object) this, z, (Object) c1Var, (byte) 0));
        this.F.setInterpolator(q53.h);
        this.F.setDuration(250L);
        this.F.start();
    }

    @Override // kg0
    public final void n(Runnable runnable) {
        this.w = (ga8) runnable;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new ow(this, (byte) 1));
        this.E.addListener(new h0(this, (byte) 13));
        this.E.setInterpolator(q53.h);
        this.E.setDuration(320L);
        this.E.start();
    }

    @Override // kg0
    public final void p() {
        o oVar = this.L;
        if (oVar.p0) {
            gl.u1(this.c);
            return;
        }
        vt vtVar = oVar.i0;
        if (vtVar.U) {
            vtVar.h(false);
            return;
        }
        if (vtVar.a0) {
            vtVar.k(false);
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
        ov1 ov1Var;
        as1 as1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof ov1) && (as1Var = (ov1Var = (ov1) eVar).a0) != null) {
            as1Var.V();
            ov1Var.a0.O0(true, false, true);
        }
        ey0 ey0Var = this.e;
        if (ey0Var == null) {
            qw qwVar = this.c;
            gl.C2(qwVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(qwVar);
            }
        } else if (!ey0Var.e) {
            ey0Var.e = true;
            try {
                ey0Var.show();
            } catch (Exception e) {
                zd4.g(e, true);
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
                qw qwVar = this.c;
                if (qwVar.getParent() instanceof View) {
                    ((View) qwVar.getParent()).invalidate();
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

    @Override // py0
    public final void release() {
        this.r = true;
        o oVar = this.L;
        m[] mVarArr = oVar.v0;
        m mVar = mVarArr[0];
        if (mVar != null && mVar.h) {
            hw hwVar = mVar.e;
            hwVar.setSwipeOffsetY((-hwVar.f) + hwVar.e);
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
        ey0 ey0Var = this.e;
        if (ey0Var != null) {
            ey0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            gl.C2(this.c);
        }
        ga8 ga8Var = this.w;
        if (ga8Var != null) {
            ga8Var.run();
            this.w = null;
        }
        o.d1.remove(oVar);
    }

    @Override // kg0
    public final boolean s() {
        qw qwVar;
        if (!this.h && !this.r && this.x > 0.5f && (qwVar = this.c) != null && qwVar.isAttachedToWindow()) {
            if (gl.V1(Utilities.l(qwVar.q0.c), qwVar.x0.y() - gl.M(20.0f), 0) < qwVar.getHeight() && this.J < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // kg0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        ey0 ey0Var = this.e;
        qw qwVar = this.c;
        gl.n3(ey0Var != null ? ey0Var.b : qwVar, f());
        ey0 ey0Var2 = this.e;
        if (ey0Var2 == null) {
            LaunchActivity.H1.H(true, true, true);
            gl.k3(qwVar, gl.B(e(etb.w0(null, etb.a7, false))) >= 0.721f);
            return;
        }
        int e = ey0Var2.a.e(etb.w0(null, etb.a7, false));
        ey0Var2.d.setColor(e);
        ey0Var2.c.invalidate();
        gl.p3(ey0Var2, e, true, null);
        gl.j3(ey0Var2, gl.B(e) >= 0.721f);
        LaunchActivity.H1.H(true, true, true);
    }

    public final int v() {
        if (!wja.s0) {
            return etb.w0(null, etb.Jl, false);
        }
        o oVar = this.L;
        return yn2.f(1.0f - (oVar.v0[0].getVisibility() != 0 ? 0.0f : 1.0f - (oVar.v0[0].getTranslationX() / oVar.v0[0].getWidth())), oVar.v0[0].getBackgroundColor(), oVar.v0[1].getBackgroundColor());
    }

    public final int w() {
        int M = gl.M(16.0f);
        View view = this.d;
        return nm9.f(20.0f, y(), M + (view == null ? gl.q.y : view.getHeight()));
    }

    @Override // kg0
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

    @Override // kg0
    public final View d() {
        return this.c;
    }

    @Override // kg0
    public final void g(int i) {
    }
}
