// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class i26 extends bw1 {
    public final /* synthetic */ t26 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i26(t26 t26Var) {
        super(null);
        this.Nd = t26Var;
    }

    @Override // bw1
    public final boolean X7() {
        return false;
    }

    @Override // bw1, l02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, tu5
    public final Activity getParentActivity() {
        return ol.X(this.Nd.getContext());
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.Nd.K1;
    }

    @Override // bw1, l02
    public final TLRPC.User i() {
        return ygc.h(this.currentAccount).f();
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
