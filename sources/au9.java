// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class au9 extends yx1 {
    public boolean ie;
    public final /* synthetic */ TL_stars.TL_starGiftUnique je;
    public final /* synthetic */ long ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.je = tL_starGiftUnique;
        this.ke = j;
        this.ie = false;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie) {
            return;
        }
        this.ie = true;
        w51 O = d61.b0(this).O(this.je.getDocument(), xo6.M0(2131752828, null), xo6.a0(null, null, 2131752829, km3.r(this.currentAccount, this.ke)));
        O.s = false;
        O.j();
        ps4 ps4Var = this.R9;
        if (ps4Var != null) {
            ps4Var.c(true);
        }
    }
}
