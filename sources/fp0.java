// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements qmc {
    public final /* synthetic */ jp0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ fp0(jp0 jp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = jp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // qmc
    public final void a(Object obj) {
        jp0 jp0Var = this.a;
        jp0Var.dismiss();
        if (this.b == null) {
            bm.g3(new d40(jp0Var, this.e, (byte) 14), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            gw1 da = gw1.da(this.c);
            da.whenFullyVisible(new gp0(da, this.d, (byte) 0));
            S.presentFragment(da);
        }
    }
}
