// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j26 extends cw1 {
    public final /* synthetic */ u26 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(u26 u26Var) {
        super(null);
        this.Qd = u26Var;
    }

    @Override // cw1
    public final boolean X7() {
        return false;
    }

    @Override // cw1, m02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, uu5
    public final Activity getParentActivity() {
        return pl.X(this.Qd.getContext());
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.Qd.K1;
    }

    @Override // cw1, m02
    public final TLRPC.User i() {
        return ygc.h(this.currentAccount).f();
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
