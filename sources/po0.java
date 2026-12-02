// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements oj, rsa, w92, z54 {
    public final /* synthetic */ xo0 a;

    public /* synthetic */ po0(xo0 xo0Var) {
        this.a = xo0Var;
    }

    @Override // rsa
    public final void k(int i) {
        xo0 xo0Var = this.a;
        int i2 = xo0Var.Y1;
        int i3 = mo0.w;
        if (i2 == 2) {
            xo0Var.e2 = i;
        } else {
            xo0Var.f2 = i;
        }
        xo0Var.h2.a.c(xo0Var.V0(), true);
        if (xo0Var.Y1 == 3) {
            xo0Var.a1(true, true);
        } else {
            xo0Var.a1(false, false);
        }
        hn0 hn0Var = xo0Var.X1;
        int V0 = xo0Var.V0();
        for (int i4 = 0; i4 < hn0Var.f.getChildCount(); i4++) {
            View childAt = hn0Var.f.getChildAt(i4);
            if (childAt instanceof qkb) {
                un unVar = ((qkb) childAt).r;
                String G = V0 <= 0 ? "" : pf6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                unVar.a();
                unVar.c(G, true, true);
            }
            if (childAt instanceof x92) {
                x92 x92Var = (x92) childAt;
                int F = hn0Var.F(x92Var.getChat());
                boolean V = ne2.V(x92Var.x);
                if (x92Var.y) {
                    x92Var.setSubtitle(F >= 1 ? pf6.G(F, V ? "Subscribers" : "Members", new Object[0]) : pf6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    x92Var.setSubtitle(pf6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        hn0Var.g(8);
        hn0Var.m(hn0Var.e.size() - 12, 12);
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        xo0 xo0Var = this.a;
        xo0Var.d2 = i * 1000;
        xo0Var.a1(false, true);
    }

    @Override // rsa
    public final void p() {
    }
}
