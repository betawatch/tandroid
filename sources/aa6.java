// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class aa6 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ TLRPC.User[] Pd;
    public final /* synthetic */ long Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = userArr;
        this.Qd = j;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        b41.b0(this).I(R.raw.contact_check, of6.a0(null, null, 2131751696, lhc.r(this.Od)), ol.O2(of6.a0(null, null, 2131751697, lhc.r(this.Pd[0])), -1, 0, new vt((Object) this, this.Qd, (byte) 18), null)).j();
    }
}
