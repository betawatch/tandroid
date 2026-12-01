// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ih9 extends ov1 {
    public boolean Nd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Od;
    public final /* synthetic */ long Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Od = tL_starGiftUnique;
        this.Pd = j;
        this.Nd = false;
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        h31 O = p31.b0(this).O(this.Od.getDocument(), ve6.M0(2131752858, null), ve6.a0(null, null, 2131752859, bh3.r(this.currentAccount, this.Pd)));
        O.s = false;
        O.j();
        sl4 sl4Var = this.L9;
        if (sl4Var != null) {
            sl4Var.c(true);
        }
    }
}
