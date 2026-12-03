// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mg6 implements hna {
    public final /* synthetic */ ug6 a;

    public mg6(ug6 ug6Var) {
        this.a = ug6Var;
    }

    @Override // hna
    public final void W() {
        ug6 ug6Var = this.a;
        ng6 ng6Var = ug6Var.R0;
        int W = ng6Var == null ? 0 : ng6Var.W(8);
        ug6Var.S0.setText(of6.G(W, "LocationStories", new Object[0]));
        kg6 kg6Var = ug6Var.Q;
        boolean z = W > 0;
        if (kg6Var.a0 != z) {
            kg6Var.a0 = z;
            kg6Var.f();
            ug6Var.R.A0(0, ol.M(200.0f), null);
        }
    }

    @Override // hna
    public final boolean Y() {
        return false;
    }

    @Override // hna
    public final lc9 e() {
        return this.a.R;
    }

    @Override // hna
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // hna
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // hna
    public final boolean u() {
        return true;
    }

    @Override // hna
    public final void K() {
    }
}
