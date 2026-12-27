// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ix0 extends qx1 {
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

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        w51.b0(this).I(R.raw.contact_check, oo6.a0(null, null, 2131751662, nee.r(this.ke)), an.S2(oo6.a0(null, null, 2131751663, nee.r(this.me.b0)), -1, 0, new hv((Object) this, this.le, (byte) 3), null)).j();
    }
}
