// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq0 implements cl, k6b, kc2, za4 {
    public final /* synthetic */ zq0 a;

    public /* synthetic */ rq0(zq0 zq0Var) {
        this.a = zq0Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        zq0 zq0Var = this.a;
        zq0Var.g2 = i * 1000;
        zq0Var.b1(false, true);
    }

    @Override // k6b
    public final void j(int i) {
        zq0 zq0Var = this.a;
        int i2 = zq0Var.b2;
        int i3 = oq0.w;
        if (i2 == 2) {
            zq0Var.h2 = i;
        } else {
            zq0Var.i2 = i;
        }
        zq0Var.k2.a.c(zq0Var.W0(), true);
        if (zq0Var.b2 == 3) {
            zq0Var.b1(true, true);
        } else {
            zq0Var.b1(false, false);
        }
        kp0 kp0Var = zq0Var.a2;
        int W0 = zq0Var.W0();
        for (int i4 = 0; i4 < kp0Var.f.getChildCount(); i4++) {
            View childAt = kp0Var.f.getChildAt(i4);
            if (childAt instanceof czb) {
                kp kpVar = ((czb) childAt).r;
                String G = W0 <= 0 ? "" : xo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                kpVar.a();
                kpVar.c(G, true, true);
            }
            if (childAt instanceof lc2) {
                lc2 lc2Var = (lc2) childAt;
                int F = kp0Var.F(lc2Var.getChat());
                boolean V = hh2.V(lc2Var.x);
                if (lc2Var.y) {
                    lc2Var.setSubtitle(F >= 1 ? xo6.G(F, V ? "Subscribers" : "Members", new Object[0]) : xo6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    lc2Var.setSubtitle(xo6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        kp0Var.g(8);
        kp0Var.m(kp0Var.e.size() - 12, 12);
    }

    @Override // k6b
    public final void o() {
    }
}
