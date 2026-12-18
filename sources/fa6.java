// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fa6 extends zw1 {
    public final /* synthetic */ ra6 ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa6(ra6 ra6Var) {
        super(null);
        this.ce = ra6Var;
    }

    @Override // zw1, t12
    public final long a() {
        return 0L;
    }

    @Override // zw1
    public final boolean b8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e, n26
    public final Activity getParentActivity() {
        return cm.X(this.ce.getContext());
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        return this.ce.u1;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // zw1, t12
    public final TLRPC.User j() {
        return ztc.h(this.currentAccount).f();
    }
}
