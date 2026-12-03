// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h26 extends bw1 {
    public final /* synthetic */ s26 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h26(s26 s26Var) {
        super(null);
        this.Nd = s26Var;
    }

    @Override // bw1
    public final boolean X7() {
        return false;
    }

    @Override // bw1, l02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, su5
    public final Activity getParentActivity() {
        return ol.X(this.Nd.getContext());
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final rtb getResourceProvider() {
        return this.Nd.K1;
    }

    @Override // bw1, l02
    public final TLRPC.User i() {
        return xgc.h(this.currentAccount).f();
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
