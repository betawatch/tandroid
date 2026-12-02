// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bo0 extends ao0 {
    @Override // ao0, sf0
    public final void d() {
        this.c.setLayoutParams(vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = ue6.a0;
        this.d.setLayoutParams(vxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = ue6.a0;
        this.e.setLayoutParams(vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        cub.W(this.e, etb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        pf0 pf0Var = this.d;
        bc0 bc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            bc0Var.f(26);
            pf0Var.k(ue6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(ue6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            pf0Var.k(ue6.M0(2131753313, null));
            bc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                bc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                bc0Var.h(-10703110, -12481584);
            } else {
                bc0Var.h(-6631068, -11945404);
            }
            setSubtitle(ue6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", ue6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        ne0 ne0Var = this.c;
        ne0Var.setImageDrawable(bc0Var);
        ne0Var.setRoundRadius(gl.M(20.0f));
    }
}
