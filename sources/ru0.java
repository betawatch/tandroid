// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ru0 extends cv1 {
    public boolean Kd;
    public final /* synthetic */ TLRPC.User Ld;
    public final /* synthetic */ long Md;
    public final /* synthetic */ rv0 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru0(rv0 rv0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Nd = rv0Var;
        this.Ld = user;
        this.Md = j;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Kd) {
            return;
        }
        this.Kd = true;
        e31.b0(this).I(R.raw.contact_check, sc6.a0(null, null, 2131751696, cec.r(this.Ld)), gl.O2(sc6.a0(null, null, 2131751697, cec.r(this.Nd.V)), -1, 0, new jt(this, this.Md, (byte) 3), null)).j();
    }
}
