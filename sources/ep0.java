// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements glc {
    public final /* synthetic */ ip0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ ep0(ip0 ip0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = ip0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // glc
    public final void a(Object obj) {
        ip0 ip0Var = this.a;
        ip0Var.dismiss();
        if (this.b == null) {
            bm.g3(new f40(ip0Var, this.e, (byte) 14), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            kw1 ga = kw1.ga(this.c);
            ga.whenFullyVisible(new fp0(ga, this.d, (byte) 0));
            S.presentFragment(ga);
        }
    }
}
