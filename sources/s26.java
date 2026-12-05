// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s26 extends bw1 {
    public final /* synthetic */ d36 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(d36 d36Var) {
        super(null);
        this.Vd = d36Var;
    }

    @Override // bw1
    public final boolean X7() {
        return false;
    }

    @Override // bw1, l02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return pl.X(this.Vd.getContext());
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final hvb getResourceProvider() {
        return this.Vd.K1;
    }

    @Override // bw1, l02
    public final TLRPC.User h() {
        return nic.h(this.currentAccount).f();
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
