// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c46 extends kw1 {
    public final /* synthetic */ o46 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c46(o46 o46Var) {
        super(null);
        this.Vd = o46Var;
    }

    @Override // kw1
    public final boolean X7() {
        return false;
    }

    @Override // kw1, u02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, lw5
    public final Activity getParentActivity() {
        return bm.X(this.Vd.getContext());
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final iwb getResourceProvider() {
        return this.Vd.q1;
    }

    @Override // kw1, u02
    public final TLRPC.User i() {
        return njc.h(this.currentAccount).f();
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
