// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
