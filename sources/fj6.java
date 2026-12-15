// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fj6 implements era {
    public final /* synthetic */ nj6 a;

    public fj6(nj6 nj6Var) {
        this.a = nj6Var;
    }

    @Override // era
    public final void W() {
        nj6 nj6Var = this.a;
        gj6 gj6Var = nj6Var.R0;
        int Y = gj6Var == null ? 0 : gj6Var.Y(8);
        nj6Var.S0.setText(hi6.G(Y, "LocationStories", new Object[0]));
        dj6 dj6Var = nj6Var.Q;
        boolean z = Y > 0;
        if (dj6Var.a0 != z) {
            dj6Var.a0 = z;
            dj6Var.f();
            nj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override // era
    public final boolean Y() {
        return false;
    }

    @Override // era
    public final dg9 d() {
        return this.a.R;
    }

    @Override // era
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // era
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // era
    public final boolean t() {
        return true;
    }

    @Override // era
    public final void K() {
    }
}
