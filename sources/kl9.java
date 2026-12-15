// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kl9 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Zd;
    public final /* synthetic */ long ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
        e41 O = m41.b0(this).O(this.Zd.getDocument(), ii6.M0(2131752860, null), ii6.a0(null, null, 2131752861, si3.r(this.currentAccount, this.ae)));
        O.s = false;
        O.j();
        rn4 rn4Var = this.L9;
        if (rn4Var != null) {
            rn4Var.c(true);
        }
    }
}
