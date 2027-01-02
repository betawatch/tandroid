// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ep0 extends dp0 {
    @Override // dp0, zg0
    public final void d() {
        this.c.setLayoutParams(f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = md6.a0;
        this.d.setLayoutParams(f2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = md6.a0;
        this.e.setLayoutParams(f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(dpc dpcVar) {
        fwe.W(this.e, eve.l5, this.a);
        boolean z = dpcVar instanceof fpc;
        xg0 xg0Var = this.d;
        md0 md0Var = this.b;
        if (z) {
            fpc fpcVar = (fpc) dpcVar;
            md0Var.f(26);
            xg0Var.k(md6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) fpcVar.stars));
            setSubtitle(md6.G(fpcVar.quantity, "AmongWinners", new Object[0]));
        } else if (dpcVar instanceof epc) {
            xg0Var.k(md6.M0(2131753283, null));
            md0Var.f(16);
            epc epcVar = (epc) dpcVar;
            int i = epcVar.months;
            if (i == 12) {
                md0Var.h(-31392, -2796986);
            } else if (i == 6) {
                md0Var.h(-10703110, -12481584);
            } else {
                md0Var.h(-6631068, -11945404);
            }
            setSubtitle(md6.G(dpcVar.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", md6.G(epcVar.months, "Months", new Object[0])));
        }
        vf0 vf0Var = this.c;
        vf0Var.setImageDrawable(md0Var);
        vf0Var.setRoundRadius(pm.M(20.0f));
    }
}
