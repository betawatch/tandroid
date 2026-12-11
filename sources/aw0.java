// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aw0 extends hw1 {
    public boolean Zd;
    public final /* synthetic */ TLRPC.User ae;
    public final /* synthetic */ long be;
    public final /* synthetic */ zw0 ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.ce = zw0Var;
        this.ae = user;
        this.be = j;
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Zd) {
            return;
        }
        this.Zd = true;
        m41.b0(this).I(R.raw.contact_check, jh6.a0(null, null, 2131751698, rjc.r(this.ae)), am.Q2(jh6.a0(null, null, 2131751699, rjc.r(this.ce.V)), -1, 0, new gu(this, this.be, (byte) 3), null)).j();
    }
}
