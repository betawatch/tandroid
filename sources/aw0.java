// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aw0 extends kw1 {
    public boolean Vd;
    public final /* synthetic */ TLRPC.User Wd;
    public final /* synthetic */ long Xd;
    public final /* synthetic */ zw0 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Yd = zw0Var;
        this.Wd = user;
        this.Xd = j;
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        m41.b0(this).I(R.raw.contact_check, kh6.a0(null, null, 2131751697, bkc.r(this.Wd)), bm.Q2(kh6.a0(null, null, 2131751698, bkc.r(this.Yd.V)), -1, 0, new gu(this, this.Xd, (byte) 3), null)).j();
    }
}
