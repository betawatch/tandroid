// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements qk, ila, d82, o34 {
    public final /* synthetic */ op0 a;

    public /* synthetic */ gp0(op0 op0Var) {
        this.a = op0Var;
    }

    @Override // ila
    public final void k(int i) {
        op0 op0Var = this.a;
        int i2 = op0Var.b2;
        int i3 = dp0.w;
        if (i2 == 2) {
            op0Var.h2 = i;
        } else {
            op0Var.i2 = i;
        }
        op0Var.k2.a.c(op0Var.W0(), true);
        if (op0Var.b2 == 3) {
            op0Var.b1(true, true);
        } else {
            op0Var.b1(false, false);
        }
        bo0 bo0Var = op0Var.a2;
        int W0 = op0Var.W0();
        for (int i4 = 0; i4 < bo0Var.f.getChildCount(); i4++) {
            View childAt = bo0Var.f.getChildAt(i4);
            if (childAt instanceof ocb) {
                xo xoVar = ((ocb) childAt).r;
                String G = W0 <= 0 ? "" : md6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                xoVar.a();
                xoVar.c(G, true, true);
            }
            if (childAt instanceof e82) {
                e82 e82Var = (e82) childAt;
                int F = bo0Var.F(e82Var.getChat());
                boolean V = lc2.V(e82Var.x);
                if (e82Var.y) {
                    e82Var.setSubtitle(F >= 1 ? md6.G(F, V ? "Subscribers" : "Members", new Object[0]) : md6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    e82Var.setSubtitle(md6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        bo0Var.g(8);
        bo0Var.m(bo0Var.e.size() - 12, 12);
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        op0 op0Var = this.a;
        op0Var.g2 = i * 1000;
        op0Var.b1(false, true);
    }

    @Override // ila
    public final void u() {
    }
}
