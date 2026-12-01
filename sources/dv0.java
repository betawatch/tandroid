// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dv0 extends ov1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ cw0 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv0(cw0 cw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = cw0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        p31.b0(this).I(R.raw.contact_check, ve6.a0(null, null, 2131751696, ogc.r(this.Od)), gl.O2(ve6.a0(null, null, 2131751697, ogc.r(this.Qd.V)), -1, 0, new ht(this, this.Pd, (byte) 3), null)).j();
    }
}
