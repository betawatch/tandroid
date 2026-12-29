// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gm9 extends yv1 {
    public boolean je;
    public final /* synthetic */ TL_stars.TL_starGiftUnique ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ke = tL_starGiftUnique;
        this.le = j;
        this.je = false;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        o41 O = v41.b0(this).O(this.ke.getDocument(), fj6.M0(2131752828, null), fj6.a0(null, null, 2131752829, gj3.r(this.currentAccount, this.le)));
        O.s = false;
        O.j();
        mo4 mo4Var = this.S9;
        if (mo4Var != null) {
            mo4Var.c(true);
        }
    }
}
