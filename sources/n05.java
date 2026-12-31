// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n05 implements vy1 {
    public final /* synthetic */ nxc a;
    public final /* synthetic */ q05 b;

    public n05(q05 q05Var, nxc nxcVar) {
        this.b = q05Var;
        this.a = nxcVar;
    }

    @Override // vy1
    public final khd L() {
        return null;
    }

    @Override // vy1
    public final void L0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // vy1
    public final boolean M0() {
        return false;
    }

    @Override // vy1
    public final nu1 X() {
        return null;
    }

    public final void a(CharSequence charSequence) {
        int i;
        q05 q05Var = this.b;
        xo xoVar = q05Var.v1;
        q05Var.k1.a(this.a, zhf.h(q05Var.a).e(), q05Var.r1.getTextWithEntities(), rf6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        q05Var.z1 = codePointCount;
        int i2 = q05Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            xoVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qg4((Object) this, (byte) 7));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        xoVar.c(rf6.E(i, ','), xoVar.getVisibility() == 0, true);
        if (xoVar.getVisibility() != 0) {
            xoVar.setVisibility(0);
            xoVar.setAlpha(0.0f);
            xoVar.setScaleX(0.5f);
            xoVar.setScaleY(0.5f);
        }
        xoVar.animate().setListener(null).cancel();
        xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            bwe.U(xoVar, ave.j7, q05Var.K0);
        } else {
            bwe.U(xoVar, ave.s6, q05Var.K0);
        }
    }

    @Override // vy1
    public final boolean e0() {
        return true;
    }

    @Override // vy1
    public final boolean n() {
        return false;
    }

    @Override // vy1
    public final int q0() {
        return 0;
    }

    @Override // vy1
    public final int r() {
        return 0;
    }

    @Override // vy1
    public final e0d r0() {
        return null;
    }

    @Override // vy1
    public final boolean s0(long j) {
        return false;
    }

    @Override // vy1
    public final bnc t() {
        return null;
    }

    @Override // vy1
    public final boolean v0() {
        return false;
    }

    @Override // vy1
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // vy1
    public final boolean y0() {
        return false;
    }

    @Override // vy1
    public final void B0() {
    }

    @Override // vy1
    public final void D() {
    }

    @Override // vy1
    public final void E0() {
    }

    @Override // vy1
    public final void I() {
    }

    @Override // vy1
    public final void O() {
    }

    @Override // vy1
    public final void P0() {
    }

    @Override // vy1
    public final void Q0() {
    }

    @Override // vy1
    public final void V0() {
    }

    @Override // vy1
    public final void W() {
    }

    @Override // vy1
    public final void Y0() {
    }

    @Override // vy1
    public final void b0() {
    }

    @Override // vy1
    public final void e1() {
    }

    @Override // vy1
    public final void f0() {
    }

    @Override // vy1
    public final void f1() {
    }

    @Override // vy1
    public final void g1() {
    }

    @Override // vy1
    public final void h0() {
    }

    @Override // vy1
    public final void i() {
    }

    @Override // vy1
    public final void j() {
    }

    @Override // vy1
    public final void l0() {
    }

    @Override // vy1
    public final void u() {
    }

    @Override // vy1
    public final void x0() {
    }

    @Override // vy1
    public final void z0() {
    }

    @Override // vy1
    public final void P(boolean z) {
    }

    @Override // vy1
    public final void X0(int i) {
    }

    @Override // vy1
    public final void a1(boolean z) {
    }

    @Override // vy1
    public final void m0(int i) {
    }

    @Override // vy1
    public final void v(float f) {
    }

    @Override // vy1
    public final void z(boolean z) {
    }

    @Override // vy1
    public final void N(float f, int i) {
    }

    @Override // vy1
    public final void H0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // vy1
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // vy1
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
