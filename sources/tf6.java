// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tf6 implements tma {
    public final /* synthetic */ bg6 a;

    public tf6(bg6 bg6Var) {
        this.a = bg6Var;
    }

    @Override // tma
    public final void V() {
        bg6 bg6Var = this.a;
        uf6 uf6Var = bg6Var.R0;
        int W = uf6Var == null ? 0 : uf6Var.W(8);
        bg6Var.S0.setText(ve6.G(W, "LocationStories", new Object[0]));
        rf6 rf6Var = bg6Var.Q;
        boolean z = W > 0;
        if (rf6Var.a0 != z) {
            rf6Var.a0 = z;
            rf6Var.f();
            bg6Var.R.A0(0, gl.M(200.0f), null);
        }
    }

    @Override // tma
    public final boolean X() {
        return false;
    }

    @Override // tma
    public final tb9 e() {
        return this.a.R;
    }

    @Override // tma
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // tma
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // tma
    public final boolean t() {
        return true;
    }

    @Override // tma
    public final void I() {
    }
}
