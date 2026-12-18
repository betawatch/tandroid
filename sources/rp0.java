// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp0 implements ck, n4b, jb2, s94 {
    public final /* synthetic */ zp0 a;

    public /* synthetic */ rp0(zp0 zp0Var) {
        this.a = zp0Var;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        zp0 zp0Var = this.a;
        zp0Var.g2 = i * 1000;
        zp0Var.a1(false, true);
    }

    @Override // n4b
    public final void n(int i) {
        zp0 zp0Var = this.a;
        int i2 = zp0Var.b2;
        int i3 = op0.w;
        if (i2 == 2) {
            zp0Var.h2 = i;
        } else {
            zp0Var.i2 = i;
        }
        zp0Var.k2.a.c(zp0Var.V0(), true);
        if (zp0Var.b2 == 3) {
            zp0Var.a1(true, true);
        } else {
            zp0Var.a1(false, false);
        }
        ko0 ko0Var = zp0Var.a2;
        int V0 = zp0Var.V0();
        for (int i4 = 0; i4 < ko0Var.f.getChildCount(); i4++) {
            View childAt = ko0Var.f.getChildAt(i4);
            if (childAt instanceof axb) {
                ko koVar = ((axb) childAt).r;
                String G = V0 <= 0 ? "" : on6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                koVar.a();
                koVar.c(G, true, true);
            }
            if (childAt instanceof kb2) {
                kb2 kb2Var = (kb2) childAt;
                int F = ko0Var.F(kb2Var.getChat());
                boolean V = dg2.V(kb2Var.x);
                if (kb2Var.y) {
                    kb2Var.setSubtitle(F >= 1 ? on6.G(F, V ? "Subscribers" : "Members", new Object[0]) : on6.M0(V ? 2131751349 : 2131754872, null));
                } else {
                    kb2Var.setSubtitle(on6.G(V0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        ko0Var.g(8);
        ko0Var.m(ko0Var.e.size() - 12, 12);
    }

    @Override // n4b
    public final void q() {
    }
}
