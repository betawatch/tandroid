// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qv0 extends cw1 {
    public boolean Qd;
    public final /* synthetic */ TLRPC.User Rd;
    public final /* synthetic */ long Sd;
    public final /* synthetic */ pw0 Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv0(pw0 pw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Td = pw0Var;
        this.Rd = user;
        this.Sd = j;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Qd) {
            return;
        }
        this.Qd = true;
        c41.b0(this).I(R.raw.contact_check, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Td.V)), -1, 0, new wt(this, this.Sd, (byte) 3), null)).j();
    }
}
