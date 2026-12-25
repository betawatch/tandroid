// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq0 implements cl, l5b, ic2, xa4 {
    public final /* synthetic */ yq0 a;

    public /* synthetic */ qq0(yq0 yq0Var) {
        this.a = yq0Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        yq0 yq0Var = this.a;
        yq0Var.g2 = i * 1000;
        yq0Var.b1(false, true);
    }

    @Override // l5b
    public final void j(int i) {
        yq0 yq0Var = this.a;
        int i2 = yq0Var.b2;
        int i3 = nq0.w;
        if (i2 == 2) {
            yq0Var.h2 = i;
        } else {
            yq0Var.i2 = i;
        }
        yq0Var.k2.a.c(yq0Var.W0(), true);
        if (yq0Var.b2 == 3) {
            yq0Var.b1(true, true);
        } else {
            yq0Var.b1(false, false);
        }
        jp0 jp0Var = yq0Var.a2;
        int W0 = yq0Var.W0();
        for (int i4 = 0; i4 < jp0Var.f.getChildCount(); i4++) {
            View childAt = jp0Var.f.getChildAt(i4);
            if (childAt instanceof wxb) {
                kp kpVar = ((wxb) childAt).r;
                String G = W0 <= 0 ? "" : uo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                kpVar.a();
                kpVar.c(G, true, true);
            }
            if (childAt instanceof jc2) {
                jc2 jc2Var = (jc2) childAt;
                int F = jp0Var.F(jc2Var.getChat());
                boolean V = fh2.V(jc2Var.x);
                if (jc2Var.y) {
                    jc2Var.setSubtitle(F >= 1 ? uo6.G(F, V ? "Subscribers" : "Members", new Object[0]) : uo6.M0(V ? 2131751313 : 2131754872, null));
                } else {
                    jc2Var.setSubtitle(uo6.G(W0, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
                }
            }
        }
        jp0Var.g(8);
        jp0Var.m(jp0Var.e.size() - 12, 12);
    }

    @Override // l5b
    public final void o() {
    }
}
