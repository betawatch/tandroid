// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tt9 extends rx1 {
    public boolean je;
    public final /* synthetic */ TL_stars.TL_starGiftUnique ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ke = tL_starGiftUnique;
        this.le = j;
        this.je = false;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        q51 O = x51.b0(this).O(this.ke.getDocument(), qo6.M0(2131752828, null), qo6.a0(null, null, 2131752829, dm3.r(this.currentAccount, this.le)));
        O.s = false;
        O.j();
        hs4 hs4Var = this.S9;
        if (hs4Var != null) {
            hs4Var.c(true);
        }
    }
}
