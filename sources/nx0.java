// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nx0 extends yx1 {
    public boolean ie;
    public final /* synthetic */ TLRPC.User je;
    public final /* synthetic */ long ke;
    public final /* synthetic */ my0 le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx0(my0 my0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.le = my0Var;
        this.je = user;
        this.ke = j;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie) {
            return;
        }
        this.ie = true;
        d61.b0(this).I(R.raw.contact_check, xo6.a0(null, null, 2131751662, uwc.r(this.je)), cn.R2(xo6.a0(null, null, 2131751663, uwc.r(this.le.b0)), -1, 0, new jv(this, this.ke, (byte) 3), null)).j();
    }
}
