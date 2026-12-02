// default package

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        h31 O = p31.b0(this).O(this.Od.getDocument(), ue6.M0(2131752858, null), ue6.a0(null, null, 2131752859, bh3.r(this.currentAccount, this.Pd)));
        O.s = false;
        O.j();
        rl4 rl4Var = this.L9;
        if (rl4Var != null) {
            rl4Var.c(true);
        }
    }
}
