// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class js9 extends zw1 {
    public boolean ce;
    public final /* synthetic */ TL_stars.TL_starGiftUnique de;
    public final /* synthetic */ long ee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.de = tL_starGiftUnique;
        this.ee = j;
        this.ce = false;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ce) {
            return;
        }
        this.ce = true;
        w41 O = d51.b0(this).O(this.de.getDocument(), on6.M0(2131752860, null), on6.a0(null, null, 2131752861, gl3.r(this.currentAccount, this.ee)));
        O.s = false;
        O.j();
        jr4 jr4Var = this.P9;
        if (jr4Var != null) {
            jr4Var.c(true);
        }
    }
}
