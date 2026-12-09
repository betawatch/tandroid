// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements bk, jva, fa2, i64 {
    public final /* synthetic */ ip0 a;

    public /* synthetic */ ap0(ip0 ip0Var) {
        this.a = ip0Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        ip0 ip0Var = this.a;
        ip0Var.d2 = i * 1000;
        ip0Var.a1(false, true);
    }

    @Override // jva
    public final void k(int i) {
        ip0 ip0Var = this.a;
        int i2 = ip0Var.Y1;
        int i3 = xo0.w;
        if (i2 == 2) {
            ip0Var.e2 = i;
        } else {
            ip0Var.f2 = i;
        }
        ip0Var.h2.a.c(ip0Var.V0(), true);
        if (ip0Var.Y1 == 3) {
            ip0Var.a1(true, true);
        } else {
            ip0Var.a1(false, false);
        }
        sn0 sn0Var = ip0Var.X1;
        int V0 = ip0Var.V0();
        for (int i4 = 0; i4 < sn0Var.f.getChildCount(); i4++) {
            View childAt = sn0Var.f.getChildAt(i4);
            if (childAt instanceof hnb) {
                io ioVar = ((hnb) childAt).r;
                String G = V0 <= 0 ? "" : kh6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                ioVar.a();
                ioVar.c(G, true, true);
            }
            if (childAt instanceof ga2) {
                ga2 ga2Var = (ga2) childAt;
                int F = sn0Var.F(ga2Var.getChat());
                boolean V = we2.V(ga2Var.x);
                if (ga2Var.y) {
                    ga2Var.setSubtitle(F >= 1 ? kh6.G(F, V ? "Subscribers" : "Members", new Object[0]) : kh6.M0(V ? 2131751348 : 2131754872, null));
                } else {
                    ga2Var.setSubtitle(kh6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        sn0Var.g(8);
        sn0Var.m(sn0Var.e.size() - 12, 12);
    }

    @Override // jva
    public final void n() {
    }
}
