// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hf9 extends zv1 {
    public boolean Md;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Nd;
    public final /* synthetic */ long Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Nd = tL_starGiftUnique;
        this.Od = j;
        this.Md = false;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Md) {
            return;
        }
        this.Md = true;
        v31 O = d41.b0(this).O(this.Nd.getDocument(), nd6.M0(2131752834, null), nd6.a0(null, null, 2131752835, fh3.r(this.currentAccount, this.Od)));
        O.s = false;
        O.j();
        xk4 xk4Var = this.K9;
        if (xk4Var != null) {
            xk4Var.c(true);
        }
    }
}
