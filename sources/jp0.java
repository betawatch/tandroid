// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp0 implements qk, eqa, u82, g54 {
    public final /* synthetic */ rp0 a;

    public /* synthetic */ jp0(rp0 rp0Var) {
        this.a = rp0Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        rp0 rp0Var = this.a;
        rp0Var.g2 = i * 1000;
        rp0Var.b1(false, true);
    }

    @Override // eqa
    public final void m(int i) {
        rp0 rp0Var = this.a;
        int i2 = rp0Var.b2;
        int i3 = gp0.w;
        if (i2 == 2) {
            rp0Var.h2 = i;
        } else {
            rp0Var.i2 = i;
        }
        rp0Var.k2.a.c(rp0Var.W0(), true);
        if (rp0Var.b2 == 3) {
            rp0Var.b1(true, true);
        } else {
            rp0Var.b1(false, false);
        }
        eo0 eo0Var = rp0Var.a2;
        int W0 = rp0Var.W0();
        for (int i4 = 0; i4 < eo0Var.f.getChildCount(); i4++) {
            View childAt = eo0Var.f.getChildAt(i4);
            if (childAt instanceof whb) {
                xo xoVar = ((whb) childAt).r;
                String G = W0 <= 0 ? "" : rf6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                xoVar.a();
                xoVar.c(G, true, true);
            }
            if (childAt instanceof v82) {
                v82 v82Var = (v82) childAt;
                int F = eo0Var.F(v82Var.getChat());
                boolean V = gd2.V(v82Var.x);
                if (v82Var.y) {
                    v82Var.setSubtitle(F >= 1 ? rf6.G(F, V ? "Subscribers" : "Members", new Object[0]) : rf6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    v82Var.setSubtitle(rf6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        eo0Var.g(8);
        eo0Var.m(eo0Var.e.size() - 12, 12);
    }

    @Override // eqa
    public final void p() {
    }
}
