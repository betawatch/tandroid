// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sf6 implements tma {
    public final /* synthetic */ ag6 a;

    public sf6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override // tma
    public final void W() {
        ag6 ag6Var = this.a;
        tf6 tf6Var = ag6Var.R0;
        int W = tf6Var == null ? 0 : tf6Var.W(8);
        ag6Var.S0.setText(ue6.G(W, "LocationStories", new Object[0]));
        qf6 qf6Var = ag6Var.Q;
        boolean z = W > 0;
        if (qf6Var.a0 != z) {
            qf6Var.a0 = z;
            qf6Var.f();
            ag6Var.R.A0(0, gl.M(200.0f), null);
        }
    }

    @Override // tma
    public final boolean Y() {
        return false;
    }

    @Override // tma
    public final ub9 e() {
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
    public final void J() {
    }
}
