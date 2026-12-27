// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lq0 extends kq0 {
    @Override // kq0, zh0
    public final void d() {
        this.c.setLayoutParams(hyg.d(40, 40.0f, (oo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = oo6.a0;
        this.d.setLayoutParams(hyg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = oo6.a0;
        this.e.setLayoutParams(hyg.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        hrd.W(this.e, fqd.l5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        xh0 xh0Var = this.d;
        je0 je0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            je0Var.f(26);
            xh0Var.k(oo6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(oo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            xh0Var.k(oo6.M0(2131753283, null));
            je0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                je0Var.h(-31392, -2796986);
            } else if (i == 6) {
                je0Var.h(-10703110, -12481584);
            } else {
                je0Var.h(-6631068, -11945404);
            }
            setSubtitle(oo6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", oo6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        vg0 vg0Var = this.c;
        vg0Var.setImageDrawable(je0Var);
        vg0Var.setRoundRadius(an.M(20.0f));
    }
}
