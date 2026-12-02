// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do0 implements gj, yra, j92, e54 {
    public final /* synthetic */ lo0 a;

    public /* synthetic */ do0(lo0 lo0Var) {
        this.a = lo0Var;
    }

    @Override // yra
    public final void l(int i) {
        lo0 lo0Var = this.a;
        int i2 = lo0Var.Y1;
        int i3 = ao0.w;
        if (i2 == 2) {
            lo0Var.e2 = i;
        } else {
            lo0Var.f2 = i;
        }
        lo0Var.h2.a.c(lo0Var.V0(), true);
        if (lo0Var.Y1 == 3) {
            lo0Var.a1(true, true);
        } else {
            lo0Var.a1(false, false);
        }
        vm0 vm0Var = lo0Var.X1;
        int V0 = lo0Var.V0();
        for (int i4 = 0; i4 < vm0Var.f.getChildCount(); i4++) {
            View childAt = vm0Var.f.getChildAt(i4);
            if (childAt instanceof xjb) {
                hn hnVar = ((xjb) childAt).r;
                String G = V0 <= 0 ? "" : ue6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                hnVar.a();
                hnVar.c(G, true, true);
            }
            if (childAt instanceof k92) {
                k92 k92Var = (k92) childAt;
                int F = vm0Var.F(k92Var.getChat());
                boolean V = ae2.V(k92Var.x);
                if (k92Var.y) {
                    k92Var.setSubtitle(F >= 1 ? ue6.G(F, V ? "Subscribers" : "Members", new Object[0]) : ue6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    k92Var.setSubtitle(ue6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        vm0Var.g(8);
        vm0Var.l(vm0Var.e.size() - 12, 12);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        lo0 lo0Var = this.a;
        lo0Var.d2 = i * 1000;
        lo0Var.a1(false, true);
    }

    @Override // yra
    public final void n() {
    }
}
