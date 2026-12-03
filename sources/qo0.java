// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements pj, rsa, x92, a64 {
    public final /* synthetic */ yo0 a;

    public /* synthetic */ qo0(yo0 yo0Var) {
        this.a = yo0Var;
    }

    @Override // rsa
    public final void k(int i) {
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
            if (childAt instanceof qkb) {
                vn vnVar = ((qkb) childAt).r;
                String G = V0 <= 0 ? "" : qf6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                vnVar.a();
                vnVar.c(G, true, true);
            }
            if (childAt instanceof y92) {
                y92 y92Var = (y92) childAt;
                int F = in0Var.F(y92Var.getChat());
                boolean V = oe2.V(y92Var.x);
                if (y92Var.y) {
                    y92Var.setSubtitle(F >= 1 ? qf6.G(F, V ? "Subscribers" : "Members", new Object[0]) : qf6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    y92Var.setSubtitle(qf6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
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

    @Override // rsa
    public final void p() {
    }
}
