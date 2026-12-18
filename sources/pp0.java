// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pp0 extends op0 {
    @Override // op0, bh0
    public final void d() {
        this.c.setLayoutParams(zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = on6.a0;
        this.d.setLayoutParams(zdf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = on6.a0;
        this.e.setLayoutParams(zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        m7c.W(this.e, j6c.l5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        zg0 zg0Var = this.d;
        ld0 ld0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            ld0Var.f(26);
            zg0Var.k(on6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(on6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            zg0Var.k(on6.M0(2131753315, null));
            ld0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                ld0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ld0Var.h(-10703110, -12481584);
            } else {
                ld0Var.h(-6631068, -11945404);
            }
            setSubtitle(on6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", on6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        xf0 xf0Var = this.c;
        xf0Var.setImageDrawable(ld0Var);
        xf0Var.setRoundRadius(cm.M(20.0f));
    }
}
