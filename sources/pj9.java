// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pj9 extends gw1 {
    public boolean Vd;
    public final /* synthetic */ TL_stars.TL_starGiftUnique Wd;
    public final /* synthetic */ long Xd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Wd = tL_starGiftUnique;
        this.Xd = j;
        this.Vd = false;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        z31 O = h41.b0(this).O(this.Wd.getDocument(), fg6.M0(2131752859, null), fg6.a0(null, null, 2131752860, ai3.r(this.currentAccount, this.Xd)));
        O.s = false;
        O.j();
        xm4 xm4Var = this.L9;
        if (xm4Var != null) {
            xm4Var.c(true);
        }
    }
}
