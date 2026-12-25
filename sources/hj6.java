// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hj6 extends wx1 {
    public boolean ie;
    public final /* synthetic */ TLRPC.User je;
    public final /* synthetic */ TLRPC.User[] ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.je = user;
        this.ke = userArr;
        this.le = j;
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie) {
            return;
        }
        this.ie = true;
        b61.b0(this).I(R.raw.contact_check, uo6.a0(null, null, 2131751662, lvc.r(this.je)), cn.R2(uo6.a0(null, null, 2131751663, lvc.r(this.ke[0])), -1, 0, new jv((Object) this, this.le, (byte) 19), null)).j();
    }
}
