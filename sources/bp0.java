// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements bk, rwa, ga2, y64 {
    public final /* synthetic */ jp0 a;

    public /* synthetic */ bp0(jp0 jp0Var) {
        this.a = jp0Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        jp0 jp0Var = this.a;
        jp0Var.d2 = i * 1000;
        jp0Var.a1(false, true);
    }

    @Override // rwa
    public final void k(int i) {
        jp0 jp0Var = this.a;
        int i2 = jp0Var.Y1;
        int i3 = yo0.w;
        if (i2 == 2) {
            jp0Var.e2 = i;
        } else {
            jp0Var.f2 = i;
        }
        jp0Var.h2.a.c(jp0Var.V0(), true);
        if (jp0Var.Y1 == 3) {
            jp0Var.a1(true, true);
        } else {
            jp0Var.a1(false, false);
        }
        tn0 tn0Var = jp0Var.X1;
        int V0 = jp0Var.V0();
        for (int i4 = 0; i4 < tn0Var.f.getChildCount(); i4++) {
            View childAt = tn0Var.f.getChildAt(i4);
            if (childAt instanceof apb) {
                jo joVar = ((apb) childAt).r;
                String G = V0 <= 0 ? "" : ki6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                joVar.a();
                joVar.c(G, true, true);
            }
            if (childAt instanceof ha2) {
                ha2 ha2Var = (ha2) childAt;
                int F = tn0Var.F(ha2Var.getChat());
                boolean V = bf2.V(ha2Var.x);
                if (ha2Var.y) {
                    ha2Var.setSubtitle(F >= 1 ? ki6.G(F, V ? "Subscribers" : "Members", new Object[0]) : ki6.M0(V ? 2131751349 : 2131754872, null));
                } else {
                    ha2Var.setSubtitle(ki6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        tn0Var.g(8);
        tn0Var.m(tn0Var.e.size() - 12, 12);
    }

    @Override // rwa
    public final void p() {
    }
}
