// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eb6 extends qx1 {
    public final /* synthetic */ pb6 je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb6(pb6 pb6Var) {
        super(null);
        this.je = pb6Var;
    }

    @Override // qx1, i22
    public final long a() {
        return 0L;
    }

    @Override // qx1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return an.X(this.je.getContext());
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.je.v1;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // qx1, i22
    public final TLRPC.User j() {
        return aee.h(this.currentAccount).f();
    }
}
