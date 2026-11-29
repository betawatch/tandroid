// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rv0 extends zv1 {
    public boolean Md;
    public final /* synthetic */ TLRPC.User Nd;
    public final /* synthetic */ long Od;
    public final /* synthetic */ qw0 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv0(qw0 qw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Pd = qw0Var;
        this.Nd = user;
        this.Od = j;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Md) {
            return;
        }
        this.Md = true;
        d41.b0(this).I(R.raw.contact_check, nd6.a0(null, null, 2131751672, nec.r(this.Nd)), hm.N2(nd6.a0(null, null, 2131751673, nec.r(this.Pd.V)), -1, 0, new ju(this, this.Od, (byte) 3), null)).j();
    }
}
