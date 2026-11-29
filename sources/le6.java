// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class le6 implements oka {
    public final /* synthetic */ te6 a;

    public le6(te6 te6Var) {
        this.a = te6Var;
    }

    @Override // oka
    public final void V() {
        te6 te6Var = this.a;
        me6 me6Var = te6Var.R0;
        int W = me6Var == null ? 0 : me6Var.W(8);
        te6Var.S0.setText(nd6.G(W, "LocationStories", new Object[0]));
        je6 je6Var = te6Var.Q;
        boolean z = W > 0;
        if (je6Var.a0 != z) {
            je6Var.a0 = z;
            je6Var.f();
            te6Var.R.y0(0, hm.L(200.0f), null);
        }
    }

    @Override // oka
    public final boolean Y() {
        return false;
    }

    @Override // oka
    public final u99 d() {
        return this.a.R;
    }

    @Override // oka
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // oka
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // oka
    public final boolean t() {
        return true;
    }

    @Override // oka
    public final void I() {
    }
}
