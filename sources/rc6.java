// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class rc6 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TLRPC.User Zd;
    public final /* synthetic */ TLRPC.User[] ae;
    public final /* synthetic */ long be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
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
        m41.b0(this).I(R.raw.contact_check, fi6.a0(null, null, 2131751698, klc.r(this.Zd)), bm.Q2(fi6.a0(null, null, 2131751699, klc.r(this.ae[0])), -1, 0, new hu((Object) this, this.be, (byte) 18), null)).j();
    }
}
