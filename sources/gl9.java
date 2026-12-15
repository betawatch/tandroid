// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gl9 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Zd;
    public final /* synthetic */ long ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Zd = tL_starGiftUnique;
        this.ae = j;
        this.Yd = false;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd) {
            return;
        }
        this.Yd = true;
        e41 O = m41.b0(this).O(this.Zd.getDocument(), fi6.M0(2131752860, null), fi6.a0(null, null, 2131752861, ri3.r(this.currentAccount, this.ae)));
        O.s = false;
        O.j();
        on4 on4Var = this.L9;
        if (on4Var != null) {
            on4Var.c(true);
        }
    }
}
