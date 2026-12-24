// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gn9 extends zv1 {
    public boolean be;
    public final /* synthetic */ TL_stars.TL_starGiftUnique ce;
    public final /* synthetic */ long de;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ce = tL_starGiftUnique;
        this.de = j;
        this.be = false;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.be) {
            return;
        }
        this.be = true;
        b41 O = j41.b0(this).O(this.ce.getDocument(), wi6.M0(2131752860, null), wi6.a0(null, null, 2131752861, qi3.r(this.currentAccount, this.de)));
        O.s = false;
        O.j();
        on4 on4Var = this.N9;
        if (on4Var != null) {
            on4Var.c(true);
        }
    }
}
