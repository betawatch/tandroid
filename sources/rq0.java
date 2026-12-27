// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq0 implements qhe {
    public final /* synthetic */ vq0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ rq0(vq0 vq0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = vq0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // qhe
    public final void a(Object obj) {
        vq0 vq0Var = this.a;
        vq0Var.dismiss();
        if (this.b == null) {
            an.i3(new y20(vq0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            rx1 ra = rx1.ra(this.c);
            ra.whenFullyVisible(new sq0(ra, this.d, (byte) 0));
            T.presentFragment(ra);
        }
    }
}
