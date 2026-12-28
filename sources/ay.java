// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ay implements zh0, uz0 {
    public ValueAnimator H;
    public ValueAnimator I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public final /* synthetic */ l O;
    public final cp a = new cp((int[]) null);
    public e b;
    public final zx c;
    public View d;
    public iz0 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public le8 w;
    public float x;
    public float y;

    public ay(l lVar, e eVar) {
        this.O = lVar;
        this.b = eVar;
        eVar.getResourceProvider();
        zx zxVar = new zx(this, eVar.getContext());
        this.c = zxVar;
        new n46(zxVar, true, new mg2(this, (byte) 3));
    }

    public final void A() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setTranslationY(Math.max(1.0f - this.x, this.n ? 0.0f : this.y) * x());
        this.c.invalidate();
    }

    @Override // zh0, uz0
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

    @Override // zh0, uz0
    public final void b(boolean z) {
        this.N = z;
        l lVar = this.O;
        lVar.y0[0].setLastVisible(z);
        lVar.y0[1].setLastVisible(false);
    }

    @Override // uz0
    public final nz0 c() {
        nz0 nz0Var = new nz0();
        l lVar = this.O;
        nz0Var.E = lVar.l0.getTitle();
        nz0Var.J = lVar;
        k kVar = lVar.y0[0];
        Bitmap bitmap = null;
        nz0Var.q = (kVar == null || !fna.q0) ? aje.v0(null, aje.yl, false) : kVar.getActionBarColor();
        k kVar2 = lVar.y0[0];
        nz0Var.r = (kVar2 == null || !fna.q0) ? aje.v0(null, aje.yl, false) : kVar2.getBackgroundColor();
        nz0Var.n = true;
        nz0Var.I = !this.J ? 0.0f : lVar.y0[0].getProgress();
        k kVar3 = lVar.y0[0];
        nz0Var.c = kVar3;
        if (kVar3 != null && kVar3.getWebView() != null) {
            bitmap = lVar.y0[0].getWebView().getFavicon();
        }
        nz0Var.F = bitmap;
        k kVar4 = nz0Var.c;
        if (kVar4 != null) {
            nz0Var.g = kVar4.getWidth();
            nz0Var.h = nz0Var.c.getHeight();
        }
        nz0Var.i = y();
        nz0Var.D = aje.I.o();
        return nz0Var;
    }

    @Override // uz0
    public final vz0 d() {
        return this.c;
    }

    @Override // zh0, android.content.DialogInterface
    public final void dismiss() {
        a(true);
    }

    @Override // zh0, uz0
    public final int e(int i) {
        float min = this.n ? 0.0f : Math.min(this.x, 1.0f - this.y) * (1.0f - this.M);
        int v = v();
        fv fvVar = this.O.l0;
        if (fvVar != null) {
            v = ro2.f(fvVar.e0, v, fvVar.y);
        }
        return ro2.f(min, i, v);
    }

    @Override // zh0
    public final boolean f() {
        int f;
        float min = this.n ? 0.0f : (1.0f - this.M) * Math.min(this.x, 1.0f - this.y);
        if (this.J && min > 0.25f) {
            if (fna.q0) {
                l lVar = this.O;
                f = ro2.f(1.0f - (lVar.y0[0].getVisibility() == 0 ? 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth()) : 0.0f), lVar.y0[0].getActionBarColor(), lVar.y0[1].getActionBarColor());
            } else {
                f = aje.v0(null, aje.yl, false);
            }
            if (nm.B(f) >= 0.721f) {
                return true;
            }
        }
        return false;
    }

    @Override // zh0
    public final boolean h() {
        return this.K && this.y <= 0.0f && this.x >= 1.0f && this.M <= 0.0f && !this.n && !this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 == null) goto L9;
     */
    @Override // zh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u41 i() {
        FrameLayout frameLayout;
        l lVar = this.O;
        boolean e = lVar.y0[0].e();
        k[] kVarArr = lVar.y0;
        if (e) {
            if (kVarArr[0].getWebView() != null) {
                frameLayout = lVar.y0[0].f;
                return new u41(frameLayout, null);
            }
            return null;
        }
        k kVar = kVarArr[0];
        j2d j2dVar = kVar.c.I;
        frameLayout = kVar;
    }

    @Override // uz0
    public final boolean j() {
        return this.f;
    }

    @Override // uz0
    public final boolean k(iz0 iz0Var) {
        this.e = iz0Var;
        if (iz0Var != null) {
            this.f = true;
        }
        return true;
    }

    public final ValueAnimator l(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        ofFloat.addUpdateListener(new xx(this, (byte) 0));
        return ofFloat;
    }

    @Override // zh0
    public final void m(Runnable runnable) {
        this.w = (le8) runnable;
    }

    public final void n(boolean z, b1 b1Var) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new xx(this, (byte) 2));
        this.I.addListener(new yx((Object) this, z, (Object) b1Var, (byte) 0));
        this.I.setInterpolator(h63.h);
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
        ofFloat.addUpdateListener(new xx(this, (byte) 1));
        this.H.addListener(new g0(this, (byte) 14));
        this.H.setInterpolator(h63.h);
        this.H.setDuration(320L);
        this.H.start();
    }

    @Override // zh0
    public final void p() {
        l lVar = this.O;
        if (lVar.s0) {
            nm.x1(this.c);
            return;
        }
        fv fvVar = lVar.l0;
        if (fvVar.a0) {
            fvVar.h(false);
            return;
        }
        if (fvVar.d0) {
            fvVar.k(false);
            return;
        }
        if (lVar.G()) {
            k kVar = lVar.y0[0];
            if (kVar.s) {
                if (!kVar.e() || kVar.getWebView() == null) {
                    return;
                }
                kVar.getWebView().goBack();
                return;
            }
        }
        if (lVar.h0.size() > 1) {
            lVar.D();
        } else {
            a(false);
        }
    }

    public final void q(e eVar) {
        yv1 yv1Var;
        rs1 rs1Var;
        this.r = false;
        this.b = eVar;
        eVar.getResourceProvider();
        if ((eVar instanceof yv1) && (rs1Var = (yv1Var = (yv1) eVar).e0) != null) {
            rs1Var.W();
            yv1Var.e0.R0(true, false, true);
        }
        iz0 iz0Var = this.e;
        if (iz0Var == null) {
            zx zxVar = this.c;
            nm.F2(zxVar);
            if (eVar.getLayoutContainer() != null) {
                eVar.getLayoutContainer().addView(zxVar);
            }
        } else if (!iz0Var.e) {
            iz0Var.e = true;
            try {
                iz0Var.show();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        l lVar = this.O;
        k kVar = lVar.y0[0];
        if (kVar != null && kVar.J) {
            if (kVar.getWebView() != null) {
                kVar.getWebView().onResume();
            }
            kVar.J = false;
        }
        k kVar2 = lVar.y0[1];
        if (kVar2 != null && kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onResume();
            }
            kVar2.J = false;
        }
        l.g1.add(lVar);
    }

    public final void r() {
        if (this.s != h()) {
            this.s = h();
            if (!(this.b.getParentLayout() instanceof ActionBarLayout)) {
                zx zxVar = this.c;
                if (zxVar.getParent() instanceof View) {
                    ((View) zxVar.getParent()).invalidate();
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

    @Override // uz0
    public final void release() {
        this.r = true;
        l lVar = this.O;
        k[] kVarArr = lVar.y0;
        k kVar = kVarArr[0];
        if (kVar != null && kVar.h) {
            rx rxVar = kVar.e;
            rxVar.setSwipeOffsetY((-rxVar.f) + rxVar.e);
            kVarArr = lVar.y0;
            kVarArr[0].h = false;
        }
        k kVar2 = kVarArr[0];
        if (kVar2 != null && !kVar2.J) {
            if (kVar2.getWebView() != null) {
                kVar2.getWebView().onPause();
            }
            kVar2.J = true;
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 != null && !kVar3.J) {
            if (kVar3.getWebView() != null) {
                kVar3.getWebView().onPause();
            }
            kVar3.J = true;
        }
        iz0 iz0Var = this.e;
        if (iz0Var != null) {
            iz0Var.b();
        }
        this.b.removeSheet(this);
        if (this.e == null) {
            nm.F2(this.c);
        }
        le8 le8Var = this.w;
        if (le8Var != null) {
            le8Var.run();
            this.w = null;
        }
        l.g1.remove(lVar);
    }

    @Override // zh0
    public final boolean s() {
        zx zxVar;
        if (!this.h && !this.r && this.x > 0.5f && (zxVar = this.c) != null && zxVar.isAttachedToWindow()) {
            if (nm.Y1(Utilities.l(zxVar.e0.c), zxVar.l0.y() - nm.M(20.0f), 0) < zxVar.getHeight() && this.M < 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // zh0
    public final boolean t(Dialog dialog) {
        return false;
    }

    public final void u() {
        iz0 iz0Var = this.e;
        zx zxVar = this.c;
        nm.r3(iz0Var != null ? iz0Var.b : zxVar, f());
        iz0 iz0Var2 = this.e;
        if (iz0Var2 == null) {
            LaunchActivity.N1.H(true, true, true);
            nm.o3(zxVar, nm.B(e(aje.v0(null, aje.U6, false))) >= 0.721f);
            return;
        }
        int e = iz0Var2.a.e(aje.v0(null, aje.U6, false));
        iz0Var2.d.setColor(e);
        iz0Var2.c.invalidate();
        nm.t3(iz0Var2, e, true, null);
        nm.n3(iz0Var2, nm.B(e) >= 0.721f);
        LaunchActivity.N1.H(true, true, true);
    }

    public final int v() {
        if (!fna.q0) {
            return aje.v0(null, aje.Bl, false);
        }
        l lVar = this.O;
        return ro2.f(1.0f - (lVar.y0[0].getVisibility() != 0 ? 0.0f : 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth())), lVar.y0[0].getBackgroundColor(), lVar.y0[1].getBackgroundColor());
    }

    @Override // zh0
    public final boolean w() {
        return this.c.isAttachedToWindow();
    }

    public final int x() {
        int M = nm.M(16.0f);
        View view = this.d;
        return g59.f(20.0f, y(), M + (view == null ? nm.q.y : view.getHeight()));
    }

    public final int y() {
        l lVar = this.O;
        int i = 0;
        k kVar = lVar.y0[0];
        float translationX = (kVar == null || kVar.getVisibility() != 0) ? 0.0f : 1.0f - (lVar.y0[0].getTranslationX() / lVar.y0[0].getWidth());
        float f = 1.0f - translationX;
        k kVar2 = lVar.y0[0];
        if (kVar2 != null && kVar2.getVisibility() == 0) {
            i = (int) (lVar.y0[0].getAlpha() * lVar.y0[0].getListTop() * translationX);
        }
        k kVar3 = lVar.y0[1];
        if (kVar3 == null || kVar3.getVisibility() != 0) {
            return i;
        }
        return i + ((int) (lVar.y0[1].getAlpha() * lVar.y0[1].getListTop() * f));
    }

    public final void z() {
        l lVar = this.O;
        lVar.y0[0].setLastVisible(this.N);
        lVar.y0[1].setLastVisible(false);
    }

    @Override // zh0
    public final View d() {
        return this.c;
    }

    @Override // zh0
    public final void g(int i) {
    }
}
