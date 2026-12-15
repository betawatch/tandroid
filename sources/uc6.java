// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class uc6 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ TLRPC.User Zd;
    public final /* synthetic */ TLRPC.User[] ae;
    public final /* synthetic */ long be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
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
        m41.b0(this).I(R.raw.contact_check, ii6.a0(null, null, 2131751698, tlc.r(this.Zd)), bm.Q2(ii6.a0(null, null, 2131751699, tlc.r(this.ae[0])), -1, 0, new hu((Object) this, this.be, (byte) 18), null)).j();
    }
}
