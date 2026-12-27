// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class us9 extends qx1 {
    public boolean je;
    public final /* synthetic */ TL_stars.TL_starGiftUnique ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ke = tL_starGiftUnique;
        this.le = j;
        this.je = false;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        p51 O = w51.b0(this).O(this.ke.getDocument(), oo6.M0(2131752828, null), oo6.a0(null, null, 2131752829, cm3.r(this.currentAccount, this.le)));
        O.s = false;
        O.j();
        gs4 gs4Var = this.S9;
        if (gs4Var != null) {
            gs4Var.c(true);
        }
    }
}
