// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class no6 implements aza {
    public final /* synthetic */ vo6 a;

    public no6(vo6 vo6Var) {
        this.a = vo6Var;
    }

    @Override // aza
    public final void c0() {
        vo6 vo6Var = this.a;
        oo6 oo6Var = vo6Var.U0;
        int W = oo6Var == null ? 0 : oo6Var.W(8);
        vo6Var.V0.setText(on6.G(W, "LocationStories", new Object[0]));
        lo6 lo6Var = vo6Var.T;
        boolean z = W > 0;
        if (lo6Var.d0 != z) {
            lo6Var.d0 = z;
            lo6Var.f();
            vo6Var.U.C0(0, cm.M(200.0f), null);
        }
    }

    @Override // aza
    public final bn9 d() {
        return this.a.U;
    }

    @Override // aza
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // aza
    public final boolean e0() {
        return false;
    }

    @Override // aza
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // aza
    public final boolean w() {
        return true;
    }

    @Override // aza
    public final void N() {
    }
}
