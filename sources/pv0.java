// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pv0 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ ow0 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv0(ow0 ow0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = ow0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        b41.b0(this).I(R.raw.contact_check, pf6.a0(null, null, 2131751696, mhc.r(this.Od)), ol.O2(pf6.a0(null, null, 2131751697, mhc.r(this.Qd.V)), -1, 0, new vt(this, this.Pd, (byte) 3), null)).j();
    }
}
