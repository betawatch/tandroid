// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mx0 extends wx1 {
    public boolean ie;
    public final /* synthetic */ TLRPC.User je;
    public final /* synthetic */ long ke;
    public final /* synthetic */ ly0 le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx0(ly0 ly0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.le = ly0Var;
        this.je = user;
        this.ke = j;
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie) {
            return;
        }
        this.ie = true;
        b61.b0(this).I(R.raw.contact_check, uo6.a0(null, null, 2131751662, lvc.r(this.je)), cn.R2(uo6.a0(null, null, 2131751663, lvc.r(this.le.b0)), -1, 0, new jv(this, this.ke, (byte) 3), null)).j();
    }
}
