// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ek9 extends hw1 {
    public boolean Zd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique ae;
    public final /* synthetic */ long be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ae = tL_starGiftUnique;
        this.be = j;
        this.Zd = false;
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Zd) {
            return;
        }
        this.Zd = true;
        e41 O = m41.b0(this).O(this.ae.getDocument(), jh6.M0(2131752860, null), jh6.a0(null, null, 2131752861, fi3.r(this.currentAccount, this.be)));
        O.s = false;
        O.j();
        an4 an4Var = this.L9;
        if (an4Var != null) {
            an4Var.c(true);
        }
    }
}
