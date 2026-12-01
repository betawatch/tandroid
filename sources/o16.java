// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o16 extends ov1 {
    public final /* synthetic */ z16 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o16(z16 z16Var) {
        super(null);
        this.Nd = z16Var;
    }

    @Override // ov1
    public final boolean W7() {
        return false;
    }

    @Override // ov1, yz1
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return gl.X(this.Nd.getContext());
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override // ov1, yz1
    public final TLRPC.User i() {
        return bgc.h(this.currentAccount).f();
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
