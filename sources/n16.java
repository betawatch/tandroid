// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n16 extends ov1 {
    public final /* synthetic */ y16 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n16(y16 y16Var) {
        super(null);
        this.Nd = y16Var;
    }

    @Override // ov1
    public final boolean X7() {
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
    public final atb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override // ov1, yz1
    public final TLRPC.User i() {
        return dgc.h(this.currentAccount).f();
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
