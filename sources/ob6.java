// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ob6 extends yx1 {
    public final /* synthetic */ zb6 ie;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob6(zb6 zb6Var) {
        super(null);
        this.ie = zb6Var;
    }

    @Override // yx1, q22
    public final long a() {
        return 0L;
    }

    @Override // yx1
    public final boolean c8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return cn.X(this.ie.getContext());
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return this.ie.v1;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // yx1, q22
    public final TLRPC.User j() {
        return hwc.h(this.currentAccount).f();
    }
}
