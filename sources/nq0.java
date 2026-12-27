// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq0 implements bl, d6b, cc2, ta4 {
    public final /* synthetic */ vq0 a;

    public /* synthetic */ nq0(vq0 vq0Var) {
        this.a = vq0Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        vq0 vq0Var = this.a;
        vq0Var.g2 = i * 1000;
        vq0Var.b1(false, true);
    }

    @Override // d6b
    public final void m(int i) {
        vq0 vq0Var = this.a;
        int i2 = vq0Var.b2;
        int i3 = kq0.w;
        if (i2 == 2) {
            vq0Var.h2 = i;
        } else {
            vq0Var.i2 = i;
        }
        vq0Var.k2.a.c(vq0Var.W0(), true);
        if (vq0Var.b2 == 3) {
            vq0Var.b1(true, true);
        } else {
            vq0Var.b1(false, false);
        }
        gp0 gp0Var = vq0Var.a2;
        int W0 = vq0Var.W0();
        for (int i4 = 0; i4 < gp0Var.f.getChildCount(); i4++) {
            View childAt = gp0Var.f.getChildAt(i4);
            if (childAt instanceof wyb) {
                ip ipVar = ((wyb) childAt).r;
                String G = W0 <= 0 ? "" : qo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                ipVar.a();
                ipVar.c(G, true, true);
            }
            if (childAt instanceof dc2) {
                dc2 dc2Var = (dc2) childAt;
                int F = gp0Var.F(dc2Var.getChat());
                boolean V = yg2.V(dc2Var.x);
                if (dc2Var.y) {
                    dc2Var.setSubtitle(F >= 1 ? qo6.G(F, V ? "Subscribers" : "Members", new Object[0]) : qo6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    dc2Var.setSubtitle(qo6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        gp0Var.g(8);
        gp0Var.m(gp0Var.e.size() - 12, 12);
    }

    @Override // d6b
    public final void p() {
    }
}
