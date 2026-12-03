// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ba6 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ TLRPC.User[] Pd;
    public final /* synthetic */ long Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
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
        b41.b0(this).I(R.raw.contact_check, pf6.a0(null, null, 2131751696, mhc.r(this.Od)), ol.O2(pf6.a0(null, null, 2131751697, mhc.r(this.Pd[0])), -1, 0, new vt((Object) this, this.Qd, (byte) 18), null)).j();
    }
}
