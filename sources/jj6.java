// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jj6 extends yx1 {
    public boolean ie;
    public final /* synthetic */ TLRPC.User je;
    public final /* synthetic */ TLRPC.User[] ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.je = user;
        this.ke = userArr;
        this.le = j;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie) {
            return;
        }
        this.ie = true;
        d61.b0(this).I(R.raw.contact_check, xo6.a0(null, null, 2131751662, uwc.r(this.je)), cn.R2(xo6.a0(null, null, 2131751663, uwc.r(this.ke[0])), -1, 0, new jv((Object) this, this.le, (byte) 19), null)).j();
    }
}
