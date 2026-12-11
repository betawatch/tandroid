// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements ak, dva, da2, g64 {
    public final /* synthetic */ jp0 a;

    public /* synthetic */ bp0(jp0 jp0Var) {
        this.a = jp0Var;
    }

    @Override // dva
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
            if (childAt instanceof dnb) {
                io ioVar = ((dnb) childAt).r;
                String G = V0 <= 0 ? "" : jh6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                ioVar.a();
                ioVar.c(G, true, true);
            }
            if (childAt instanceof ea2) {
                ea2 ea2Var = (ea2) childAt;
                int F = tn0Var.F(ea2Var.getChat());
                boolean V = ve2.V(ea2Var.x);
                if (ea2Var.y) {
                    ea2Var.setSubtitle(F >= 1 ? jh6.G(F, V ? "Subscribers" : "Members", new Object[0]) : jh6.M0(V ? 2131751349 : 2131754872, null));
                } else {
                    ea2Var.setSubtitle(jh6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        tn0Var.g(8);
        tn0Var.m(tn0Var.e.size() - 12, 12);
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        jp0 jp0Var = this.a;
        jp0Var.d2 = i * 1000;
        jp0Var.a1(false, true);
    }

    @Override // dva
    public final void n() {
    }
}
