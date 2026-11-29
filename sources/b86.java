// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class b86 extends zv1 {
    public boolean Md;
    public final /* synthetic */ TLRPC.User Nd;
    public final /* synthetic */ TLRPC.User[] Od;
    public final /* synthetic */ long Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b86(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Nd = user;
        this.Od = userArr;
        this.Pd = j;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Md) {
            return;
        }
        this.Md = true;
        d41.b0(this).I(R.raw.contact_check, nd6.a0(null, null, 2131751672, nec.r(this.Nd)), hm.N2(nd6.a0(null, null, 2131751673, nec.r(this.Od[0])), -1, 0, new ju((Object) this, this.Pd, (byte) 18), null)).j();
    }
}
