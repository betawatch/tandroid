// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ra6 extends gw1 {
    public boolean Vd;
    public final /* synthetic */ TLRPC.User Wd;
    public final /* synthetic */ TLRPC.User[] Xd;
    public final /* synthetic */ long Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Wd = user;
        this.Xd = userArr;
        this.Yd = j;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        h41.b0(this).I(R.raw.contact_check, fg6.a0(null, null, 2131751697, ijc.r(this.Wd)), ul.P2(fg6.a0(null, null, 2131751698, ijc.r(this.Xd[0])), -1, 0, new bu((Object) this, this.Yd, (byte) 18), null)).j();
    }
}
