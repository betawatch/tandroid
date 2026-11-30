// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements hj, tqa, p82, j44 {
    public final /* synthetic */ ao0 a;

    public /* synthetic */ sn0(ao0 ao0Var) {
        this.a = ao0Var;
    }

    @Override // tqa
    public final void l(int i) {
        ao0 ao0Var = this.a;
        int i2 = ao0Var.c2;
        int i3 = pn0.w;
        if (i2 == 2) {
            ao0Var.i2 = i;
        } else {
            ao0Var.j2 = i;
        }
        ao0Var.l2.a.c(ao0Var.b1(), true);
        if (ao0Var.c2 == 3) {
            ao0Var.g1(true, true);
        } else {
            ao0Var.g1(false, false);
        }
        km0 km0Var = ao0Var.b2;
        int b1 = ao0Var.b1();
        for (int i4 = 0; i4 < km0Var.f.getChildCount(); i4++) {
            View childAt = km0Var.f.getChildAt(i4);
            if (childAt instanceof rib) {
                in inVar = ((rib) childAt).r;
                String G = b1 <= 0 ? "" : xd6.G(b1, "BoostingBoostsCountTitle", Integer.valueOf(b1));
                inVar.a();
                inVar.c(G, true, true);
            }
            if (childAt instanceof q82) {
                q82 q82Var = (q82) childAt;
                int F = km0Var.F(q82Var.getChat());
                boolean V = gd2.V(q82Var.x);
                if (q82Var.y) {
                    q82Var.setSubtitle(F >= 1 ? xd6.G(F, V ? "Subscribers" : "Members", new Object[0]) : xd6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    q82Var.setSubtitle(xd6.G(b1, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        km0Var.g(8);
        km0Var.l(km0Var.e.size() - 12, 12);
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        ao0 ao0Var = this.a;
        ao0Var.h2 = i * 1000;
        ao0Var.g1(false, true);
    }

    @Override // tqa
    public final void o() {
    }
}
