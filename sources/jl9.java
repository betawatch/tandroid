// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jl9 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Zd;
    public final /* synthetic */ long ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
        e41 O = m41.b0(this).O(this.Zd.getDocument(), hi6.M0(2131752860, null), hi6.a0(null, null, 2131752861, si3.r(this.currentAccount, this.ae)));
        O.s = false;
        O.j();
        qn4 qn4Var = this.L9;
        if (qn4Var != null) {
            qn4Var.c(true);
        }
    }
}
