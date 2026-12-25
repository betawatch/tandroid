// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lb6 extends wx1 {
    public final /* synthetic */ wb6 ie;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb6(wb6 wb6Var) {
        super(null);
        this.ie = wb6Var;
    }

    @Override // wx1, o22
    public final long a() {
        return 0L;
    }

    @Override // wx1
    public final boolean d8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return cn.X(this.ie.getContext());
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        return this.ie.v1;
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // wx1, o22
    public final TLRPC.User j() {
        return yuc.h(this.currentAccount).f();
    }
}
