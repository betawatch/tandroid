// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class to0 extends so0 {
    @Override // so0, lg0
    public final void d() {
        this.c.setLayoutParams(n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = fg6.a0;
        this.d.setLayoutParams(n0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = fg6.a0;
        this.e.setLayoutParams(n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        qwb.W(this.e, svb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        ig0 ig0Var = this.d;
        uc0 uc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            uc0Var.f(26);
            ig0Var.k(fg6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(fg6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ig0Var.k(fg6.M0(2131753314, null));
            uc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                uc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                uc0Var.h(-10703110, -12481584);
            } else {
                uc0Var.h(-6631068, -11945404);
            }
            setSubtitle(fg6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", fg6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        gf0 gf0Var = this.c;
        gf0Var.setImageDrawable(uc0Var);
        gf0Var.setRoundRadius(ul.M(20.0f));
    }
}
