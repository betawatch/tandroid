// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements hk, tpa, l92, c54 {
    public final /* synthetic */ ap0 a;

    public /* synthetic */ so0(ap0 ap0Var) {
        this.a = ap0Var;
    }

    @Override // tpa
    public final void l(int i) {
        ap0 ap0Var = this.a;
        int i2 = ap0Var.c2;
        int i3 = po0.w;
        if (i2 == 2) {
            ap0Var.i2 = i;
        } else {
            ap0Var.j2 = i;
        }
        ap0Var.l2.a.c(ap0Var.b1(), true);
        if (ap0Var.c2 == 3) {
            ap0Var.g1(true, true);
        } else {
            ap0Var.g1(false, false);
        }
        kn0 kn0Var = ap0Var.b2;
        int b1 = ap0Var.b1();
        for (int i4 = 0; i4 < kn0Var.f.getChildCount(); i4++) {
            View childAt = kn0Var.f.getChildAt(i4);
            if (childAt instanceof uhb) {
                jo joVar = ((uhb) childAt).r;
                String G = b1 <= 0 ? "" : nd6.G(b1, "BoostingBoostsCountTitle", Integer.valueOf(b1));
                joVar.a();
                joVar.c(G, true, true);
            }
            if (childAt instanceof m92) {
                m92 m92Var = (m92) childAt;
                int F = kn0Var.F(m92Var.getChat());
                boolean V = de2.V(m92Var.x);
                if (m92Var.y) {
                    m92Var.setSubtitle(F >= 1 ? nd6.G(F, V ? "Subscribers" : "Members", new Object[0]) : nd6.M0(V ? 2131751323 : 2131754872, null));
                } else {
                    m92Var.setSubtitle(nd6.G(b1, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        kn0Var.g(8);
        kn0Var.l(kn0Var.e.size() - 12, 12);
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        ap0 ap0Var = this.a;
        ap0Var.h2 = i * 1000;
        ap0Var.g1(false, true);
    }

    @Override // tpa
    public final void n() {
    }
}
