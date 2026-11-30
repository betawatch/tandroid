// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class g76 extends cv1 {
    public boolean Kd;
    public final /* synthetic */ TLRPC.User Ld;
    public final /* synthetic */ TLRPC.User[] Md;
    public final /* synthetic */ long Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g76(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Ld = user;
        this.Md = userArr;
        this.Nd = j;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Kd) {
            return;
        }
        this.Kd = true;
        e31.b0(this).I(R.raw.contact_check, sc6.a0(null, null, 2131751696, cec.r(this.Ld)), gl.O2(sc6.a0(null, null, 2131751697, cec.r(this.Md[0])), -1, 0, new jt((Object) this, this.Nd, (byte) 18), null)).j();
    }
}
