// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ej9 extends bw1 {
    public boolean Vd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Wd;
    public final /* synthetic */ long Xd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Wd = tL_starGiftUnique;
        this.Xd = j;
        this.Vd = false;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        u31 O = c41.b0(this).O(this.Wd.getDocument(), ag6.M0(2131752858, null), ag6.a0(null, null, 2131752859, uh3.r(this.currentAccount, this.Xd)));
        O.s = false;
        O.j();
        vm4 vm4Var = this.L9;
        if (vm4Var != null) {
            vm4Var.c(true);
        }
    }
}
