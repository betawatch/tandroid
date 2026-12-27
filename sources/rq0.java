// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq0 implements ege {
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

    @Override // ege
    public final void a(Object obj) {
        vq0 vq0Var = this.a;
        vq0Var.dismiss();
        if (this.b == null) {
            an.i3(new y20(vq0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            qx1 ra = qx1.ra(this.c);
            ra.whenFullyVisible(new sq0(ra, this.d, (byte) 0));
            T.presentFragment(ra);
        }
    }
}
