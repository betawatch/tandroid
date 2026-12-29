// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class op0 extends np0 {
    @Override // np0, gh0
    public final void d() {
        this.c.setLayoutParams(euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = fj6.a0;
        this.d.setLayoutParams(euh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = fj6.a0;
        this.e.setLayoutParams(euh.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(ymc ymcVar) {
        ane.W(this.e, yle.l5, this.a);
        boolean z = ymcVar instanceof anc;
        eh0 eh0Var = this.d;
        sd0 sd0Var = this.b;
        if (z) {
            anc ancVar = (anc) ymcVar;
            sd0Var.f(26);
            eh0Var.k(fj6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) ancVar.stars));
            setSubtitle(fj6.G(ancVar.quantity, "AmongWinners", new Object[0]));
        } else if (ymcVar instanceof zmc) {
            eh0Var.k(fj6.M0(2131753283, null));
            sd0Var.f(16);
            zmc zmcVar = (zmc) ymcVar;
            int i = zmcVar.months;
            if (i == 12) {
                sd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                sd0Var.h(-10703110, -12481584);
            } else {
                sd0Var.h(-6631068, -11945404);
            }
            setSubtitle(fj6.G(ymcVar.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", fj6.G(zmcVar.months, "Months", new Object[0])));
        }
        cg0 cg0Var = this.c;
        cg0Var.setImageDrawable(sd0Var);
        cg0Var.setRoundRadius(nm.M(20.0f));
    }
}
