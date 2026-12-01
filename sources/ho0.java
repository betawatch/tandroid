// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements shc {
    public final /* synthetic */ lo0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ ho0(lo0 lo0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = lo0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // shc
    public final void a(Object obj) {
        lo0 lo0Var = this.a;
        lo0Var.dismiss();
        if (this.b == null) {
            gl.e3(new j30(lo0Var, this.e, (byte) 13), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            ov1 fa = ov1.fa(this.c);
            fa.whenFullyVisible(new io0(fa, this.d, (byte) 0));
            S.presentFragment(fa);
        }
    }
}
