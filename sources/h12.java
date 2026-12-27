// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h12 extends qx1 {
    public boolean je;
    public final /* synthetic */ TLRPC.User ke;
    public final /* synthetic */ TLRPC.User le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h12(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.ke = user;
        this.le = user2;
        this.me = j;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        w51.b0(this).I(R.raw.contact_check, oo6.a0(null, null, 2131751662, nee.r(this.ke)), an.S2(oo6.a0(null, null, 2131751663, nee.r(this.le)), -1, 0, new hv(this, this.me, (byte) 6), null)).j();
    }
}
