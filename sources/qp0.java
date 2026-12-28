// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp0 implements ok, bva, aa2, d74 {
    public final /* synthetic */ yp0 a;

    public /* synthetic */ qp0(yp0 yp0Var) {
        this.a = yp0Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        yp0 yp0Var = this.a;
        yp0Var.g2 = i * 1000;
        yp0Var.b1(false, true);
    }

    @Override // bva
    public final void m(int i) {
        yp0 yp0Var = this.a;
        int i2 = yp0Var.b2;
        int i3 = np0.w;
        if (i2 == 2) {
            yp0Var.h2 = i;
        } else {
            yp0Var.i2 = i;
        }
        yp0Var.k2.a.c(yp0Var.W0(), true);
        if (yp0Var.b2 == 3) {
            yp0Var.b1(true, true);
        } else {
            yp0Var.b1(false, false);
        }
        ko0 ko0Var = yp0Var.a2;
        int W0 = yp0Var.W0();
        for (int i4 = 0; i4 < ko0Var.f.getChildCount(); i4++) {
            View childAt = ko0Var.f.getChildAt(i4);
            if (childAt instanceof zmb) {
                vo voVar = ((zmb) childAt).r;
                String G = W0 <= 0 ? "" : ki6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                voVar.a();
                voVar.c(G, true, true);
            }
            if (childAt instanceof ba2) {
                ba2 ba2Var = (ba2) childAt;
                int F = ko0Var.F(ba2Var.getChat());
                boolean V = pe2.V(ba2Var.x);
                if (ba2Var.y) {
                    ba2Var.setSubtitle(F >= 1 ? ki6.G(F, V ? "Subscribers" : "Members", new Object[0]) : ki6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    ba2Var.setSubtitle(ki6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        ko0Var.g(8);
        ko0Var.m(ko0Var.e.size() - 12, 12);
    }

    @Override // bva
    public final void o() {
    }
}
