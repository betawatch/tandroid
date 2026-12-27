// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dj6 extends rx1 {
    public boolean je;
    public final /* synthetic */ TLRPC.User ke;
    public final /* synthetic */ TLRPC.User[] le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ke = user;
        this.le = userArr;
        this.me = j;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        x51.b0(this).I(R.raw.contact_check, qo6.a0(null, null, 2131751662, zfe.r(this.ke)), an.S2(qo6.a0(null, null, 2131751663, zfe.r(this.le[0])), -1, 0, new hv((Object) this, this.me, (byte) 18), null)).j();
    }
}
