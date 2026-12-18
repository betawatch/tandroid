// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class r02 extends zw1 {
    public boolean ce;
    public final /* synthetic */ TLRPC.User de;
    public final /* synthetic */ TLRPC.User ee;
    public final /* synthetic */ long fe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r02(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.de = user;
        this.ee = user2;
        this.fe = j;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ce) {
            return;
        }
        this.ce = true;
        d51.b0(this).I(R.raw.contact_check, on6.a0(null, null, 2131751698, muc.r(this.de)), cm.Q2(on6.a0(null, null, 2131751699, muc.r(this.ee)), -1, 0, new ju(this, this.fe, (byte) 6), null)).j();
    }
}
