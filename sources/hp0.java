// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hp0 extends gp0 {
    @Override // gp0, ah0
    public final void d() {
        this.c.setLayoutParams(g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = rf6.a0;
        this.d.setLayoutParams(g2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = rf6.a0;
        this.e.setLayoutParams(g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(upc upcVar) {
        bwe.W(this.e, ave.l5, this.a);
        boolean z = upcVar instanceof wpc;
        yg0 yg0Var = this.d;
        nd0 nd0Var = this.b;
        if (z) {
            wpc wpcVar = (wpc) upcVar;
            nd0Var.f(26);
            yg0Var.k(rf6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) wpcVar.stars));
            setSubtitle(rf6.G(wpcVar.quantity, "AmongWinners", new Object[0]));
        } else if (upcVar instanceof vpc) {
            yg0Var.k(rf6.M0(2131753283, null));
            nd0Var.f(16);
            vpc vpcVar = (vpc) upcVar;
            int i = vpcVar.months;
            if (i == 12) {
                nd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                nd0Var.h(-10703110, -12481584);
            } else {
                nd0Var.h(-6631068, -11945404);
            }
            setSubtitle(rf6.G(upcVar.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", rf6.G(vpcVar.months, "Months", new Object[0])));
        }
        wf0 wf0Var = this.c;
        wf0Var.setImageDrawable(nd0Var);
        wf0Var.setRoundRadius(pm.M(20.0f));
    }
}
