// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to0 implements pic {
    public final /* synthetic */ xo0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ to0(xo0 xo0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = xo0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // pic
    public final void a(Object obj) {
        xo0 xo0Var = this.a;
        xo0Var.dismiss();
        if (this.b == null) {
            ol.e3(new w30(xo0Var, this.e, (byte) 13), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            bw1 ga = bw1.ga(this.c);
            ga.whenFullyVisible(new uo0(ga, this.d, (byte) 0));
            S.presentFragment(ga);
        }
    }
}
