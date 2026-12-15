// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tc6 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TLRPC.User Zd;
    public final /* synthetic */ TLRPC.User[] ae;
    public final /* synthetic */ long be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Zd = user;
        this.ae = userArr;
        this.be = j;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd) {
            return;
        }
        this.Yd = true;
        m41.b0(this).I(R.raw.contact_check, hi6.a0(null, null, 2131751698, rlc.r(this.Zd)), bm.Q2(hi6.a0(null, null, 2131751699, rlc.r(this.ae[0])), -1, 0, new hu((Object) this, this.be, (byte) 18), null)).j();
    }
}
