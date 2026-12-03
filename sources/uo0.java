// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo0 implements qic {
    public final /* synthetic */ yo0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ uo0(yo0 yo0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = yo0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // qic
    public final void a(Object obj) {
        yo0 yo0Var = this.a;
        yo0Var.dismiss();
        if (this.b == null) {
            pl.f3(new x30(yo0Var, this.e, (byte) 13), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            cw1 ga = cw1.ga(this.c);
            ga.whenFullyVisible(new vo0(ga, this.d, (byte) 0));
            S.presentFragment(ga);
        }
    }
}
