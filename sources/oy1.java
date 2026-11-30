// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class oy1 extends cv1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ TLRPC.User Pd;
    public final /* synthetic */ long Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = user2;
        this.Qd = j;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        e31.b0(this).I(R.raw.contact_check, xd6.a0(null, null, 2131751696, jfc.r(this.Od)), hl.O2(xd6.a0(null, null, 2131751697, jfc.r(this.Pd)), -1, 0, new jt(this, this.Qd, (byte) 6), null)).j();
    }
}
