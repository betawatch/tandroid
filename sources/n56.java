// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n56 extends zv1 {
    public final /* synthetic */ y56 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n56(y56 y56Var) {
        super(null);
        this.be = y56Var;
    }

    @Override // zv1
    public final boolean V7() {
        return false;
    }

    @Override // zv1, k02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, vx5
    public final Activity getParentActivity() {
        return bm.X(this.be.getContext());
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
        return this.be.s1;
    }

    @Override // zv1, k02
    public final TLRPC.User i() {
        return znc.h(this.currentAccount).f();
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
