// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ca6 extends cw1 {
    public boolean Qd;
    public final /* synthetic */ TLRPC.User Rd;
    public final /* synthetic */ TLRPC.User[] Sd;
    public final /* synthetic */ long Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Rd = user;
        this.Sd = userArr;
        this.Td = j;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Qd) {
            return;
        }
        this.Qd = true;
        c41.b0(this).I(R.raw.contact_check, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Sd[0])), -1, 0, new wt((Object) this, this.Td, (byte) 18), null)).j();
    }
}
