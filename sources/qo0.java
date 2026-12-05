// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements pj, dua, w92, a64 {
    public final /* synthetic */ yo0 a;

    public /* synthetic */ qo0(yo0 yo0Var) {
        this.a = yo0Var;
    }

    @Override // dua
    public final void l(int i) {
        yo0 yo0Var = this.a;
        int i2 = yo0Var.Y1;
        int i3 = no0.w;
        if (i2 == 2) {
            yo0Var.e2 = i;
        } else {
            yo0Var.f2 = i;
        }
        yo0Var.h2.a.c(yo0Var.V0(), true);
        if (yo0Var.Y1 == 3) {
            yo0Var.a1(true, true);
        } else {
            yo0Var.a1(false, false);
        }
        in0 in0Var = yo0Var.X1;
        int V0 = yo0Var.V0();
        for (int i4 = 0; i4 < in0Var.f.getChildCount(); i4++) {
            View childAt = in0Var.f.getChildAt(i4);
            if (childAt instanceof dmb) {
                vn vnVar = ((dmb) childAt).r;
                String G = V0 <= 0 ? "" : ag6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                vnVar.a();
                vnVar.c(G, true, true);
            }
            if (childAt instanceof x92) {
                x92 x92Var = (x92) childAt;
                int F = in0Var.F(x92Var.getChat());
                boolean V = ne2.V(x92Var.x);
                if (x92Var.y) {
                    x92Var.setSubtitle(F >= 1 ? ag6.G(F, V ? "Subscribers" : "Members", new Object[0]) : ag6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    x92Var.setSubtitle(ag6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        in0Var.g(8);
        in0Var.m(in0Var.e.size() - 12, 12);
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        yo0 yo0Var = this.a;
        yo0Var.d2 = i * 1000;
        yo0Var.a1(false, true);
    }

    @Override // dua
    public final void p() {
    }
}
