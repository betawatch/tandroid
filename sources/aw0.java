// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aw0 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TLRPC.User Zd;
    public final /* synthetic */ long ae;
    public final /* synthetic */ zw0 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.be = zw0Var;
        this.Zd = user;
        this.ae = j;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd) {
            return;
        }
        this.Yd = true;
        m41.b0(this).I(R.raw.contact_check, ki6.a0(null, null, 2131751698, wlc.r(this.Zd)), bm.Q2(ki6.a0(null, null, 2131751699, wlc.r(this.be.V)), -1, 0, new hu(this, this.ae, (byte) 3), null)).j();
    }
}
