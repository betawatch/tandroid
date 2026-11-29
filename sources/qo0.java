// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qo0 extends po0 {
    @Override // po0, ig0
    public final void d() {
        this.c.setLayoutParams(dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = nd6.a0;
        this.d.setLayoutParams(dve.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = nd6.a0;
        this.e.setLayoutParams(dve.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        asb.W(this.e, brb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        fg0 fg0Var = this.d;
        rc0 rc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            rc0Var.f(26);
            fg0Var.k(nd6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(nd6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            fg0Var.k(nd6.M0(2131753289, null));
            rc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                rc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                rc0Var.h(-10703110, -12481584);
            } else {
                rc0Var.h(-6631068, -11945404);
            }
            setSubtitle(nd6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", nd6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        df0 df0Var = this.c;
        df0Var.setImageDrawable(rc0Var);
        df0Var.setRoundRadius(hm.L(20.0f));
    }
}
