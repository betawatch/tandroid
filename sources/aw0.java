// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        m41.b0(this).I(R.raw.contact_check, fi6.a0(null, null, 2131751698, klc.r(this.Zd)), bm.Q2(fi6.a0(null, null, 2131751699, klc.r(this.be.V)), -1, 0, new hu(this, this.ae, (byte) 3), null)).j();
    }
}
