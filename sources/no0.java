// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class no0 extends mo0 {
    @Override // mo0, fg0
    public final void d() {
        this.c.setLayoutParams(tye.d(40, 40.0f, (pf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = pf6.a0;
        this.d.setLayoutParams(tye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = pf6.a0;
        this.e.setLayoutParams(tye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        vub.W(this.e, xtb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        cg0 cg0Var = this.d;
        oc0 oc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            oc0Var.f(26);
            cg0Var.k(pf6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(pf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            cg0Var.k(pf6.M0(2131753313, null));
            oc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                oc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                oc0Var.h(-10703110, -12481584);
            } else {
                oc0Var.h(-6631068, -11945404);
            }
            setSubtitle(pf6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", pf6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        af0 af0Var = this.c;
        af0Var.setImageDrawable(oc0Var);
        af0Var.setRoundRadius(ol.M(20.0f));
    }
}
