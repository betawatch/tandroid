// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements gj, lpa, o82, g44 {
    public final /* synthetic */ ao0 a;

    public /* synthetic */ sn0(ao0 ao0Var) {
        this.a = ao0Var;
    }

    @Override // lpa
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
            if (childAt instanceof khb) {
                hn hnVar = ((khb) childAt).r;
                String G = b1 <= 0 ? "" : sc6.G(b1, "BoostingBoostsCountTitle", Integer.valueOf(b1));
                hnVar.a();
                hnVar.c(G, true, true);
            }
            if (childAt instanceof p82) {
                p82 p82Var = (p82) childAt;
                int F = km0Var.F(p82Var.getChat());
                boolean V = fd2.V(p82Var.x);
                if (p82Var.y) {
                    p82Var.setSubtitle(F >= 1 ? sc6.G(F, V ? "Subscribers" : "Members", new Object[0]) : sc6.M0(V ? 2131751347 : 2131754872, null));
                } else {
                    p82Var.setSubtitle(sc6.G(b1, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        km0Var.g(8);
        km0Var.l(km0Var.e.size() - 12, 12);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ao0 ao0Var = this.a;
        ao0Var.h2 = i * 1000;
        ao0Var.g1(false, true);
    }

    @Override // lpa
    public final void n() {
    }
}
