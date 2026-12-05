// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qv0 extends bw1 {
    public boolean Vd;
    public final /* synthetic */ TLRPC.User Wd;
    public final /* synthetic */ long Xd;
    public final /* synthetic */ pw0 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv0(pw0 pw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Yd = pw0Var;
        this.Wd = user;
        this.Xd = j;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd) {
            return;
        }
        this.Vd = true;
        c41.b0(this).I(R.raw.contact_check, ag6.a0(null, null, 2131751696, bjc.r(this.Wd)), pl.P2(ag6.a0(null, null, 2131751697, bjc.r(this.Yd.V)), -1, 0, new wt(this, this.Xd, (byte) 3), null)).j();
    }
}
