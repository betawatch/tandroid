// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ru0 extends cv1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ rv0 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru0(rv0 rv0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = rv0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        e31.b0(this).I(R.raw.contact_check, xd6.a0(null, null, 2131751696, jfc.r(this.Od)), hl.O2(xd6.a0(null, null, 2131751697, jfc.r(this.Qd.V)), -1, 0, new jt(this, this.Pd, (byte) 3), null)).j();
    }
}
