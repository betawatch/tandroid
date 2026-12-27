// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ix0 extends rx1 {
    public boolean je;
    public final /* synthetic */ TLRPC.User ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ hy0 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix0(hy0 hy0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.me = hy0Var;
        this.ke = user;
        this.le = j;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        x51.b0(this).I(R.raw.contact_check, qo6.a0(null, null, 2131751662, zfe.r(this.ke)), an.S2(qo6.a0(null, null, 2131751663, zfe.r(this.me.b0)), -1, 0, new hv(this, this.le, (byte) 3), null)).j();
    }
}
