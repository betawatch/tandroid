// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp0 implements cqc {
    public final /* synthetic */ hp0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ dp0(hp0 hp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = hp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // cqc
    public final void a(Object obj) {
        hp0 hp0Var = this.a;
        hp0Var.dismiss();
        if (this.b == null) {
            bm.h3(new d40(hp0Var, this.e, (byte) 14), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            zv1 fa = zv1.fa(this.c);
            fa.whenFullyVisible(new ep0(fa, this.d, (byte) 0));
            T.presentFragment(fa);
        }
    }
}
