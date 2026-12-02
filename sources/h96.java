// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class h96 extends ov1 {
    public boolean Nd;
    public final /* synthetic */ TLRPC.User Od;
    public final /* synthetic */ TLRPC.User[] Pd;
    public final /* synthetic */ long Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h96(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = userArr;
        this.Qd = j;
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd) {
            return;
        }
        this.Nd = true;
        p31.b0(this).I(R.raw.contact_check, ue6.a0(null, null, 2131751696, rgc.r(this.Od)), gl.O2(ue6.a0(null, null, 2131751697, rgc.r(this.Pd[0])), -1, 0, new ht((Object) this, this.Qd, (byte) 18), null)).j();
    }
}
