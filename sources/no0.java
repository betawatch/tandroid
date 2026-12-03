// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class no0 extends mo0 {
    @Override // mo0, fg0
    public final void d() {
        this.c.setLayoutParams(sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = of6.a0;
        this.d.setLayoutParams(sye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = of6.a0;
        this.e.setLayoutParams(sye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        uub.W(this.e, wtb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        cg0 cg0Var = this.d;
        oc0 oc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            oc0Var.f(26);
            cg0Var.k(of6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(of6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            cg0Var.k(of6.M0(2131753313, null));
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
            setSubtitle(of6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", of6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        af0 af0Var = this.c;
        af0Var.setImageDrawable(oc0Var);
        af0Var.setRoundRadius(ol.M(20.0f));
    }
}
