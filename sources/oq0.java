// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oq0 extends nq0 {
    @Override // nq0, ci0
    public final void d() {
        this.c.setLayoutParams(eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = uo6.a0;
        this.d.setLayoutParams(eff.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = uo6.a0;
        this.e.setLayoutParams(eff.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        f8c.W(this.e, d7c.l5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        ai0 ai0Var = this.d;
        le0 le0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            le0Var.f(26);
            ai0Var.k(uo6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(uo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ai0Var.k(uo6.M0(2131753283, null));
            le0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                le0Var.h(-31392, -2796986);
            } else if (i == 6) {
                le0Var.h(-10703110, -12481584);
            } else {
                le0Var.h(-6631068, -11945404);
            }
            setSubtitle(uo6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", uo6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        yg0 yg0Var = this.c;
        yg0Var.setImageDrawable(le0Var);
        yg0Var.setRoundRadius(cn.M(20.0f));
    }
}
