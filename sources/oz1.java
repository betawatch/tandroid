// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class oz1 extends cw1 {
    public boolean Qd;
    public final /* synthetic */ TLRPC.User Rd;
    public final /* synthetic */ TLRPC.User Sd;
    public final /* synthetic */ long Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Rd = user;
        this.Sd = user2;
        this.Td = j;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Qd) {
            return;
        }
        this.Qd = true;
        c41.b0(this).I(R.raw.contact_check, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Sd)), -1, 0, new wt(this, this.Td, (byte) 6), null)).j();
    }
}
