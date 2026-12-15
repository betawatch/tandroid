// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ij6 implements hra {
    public final /* synthetic */ qj6 a;

    public ij6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override // hra
    public final void W() {
        qj6 qj6Var = this.a;
        jj6 jj6Var = qj6Var.R0;
        int Y = jj6Var == null ? 0 : jj6Var.Y(8);
        qj6Var.S0.setText(ki6.G(Y, "LocationStories", new Object[0]));
        gj6 gj6Var = qj6Var.Q;
        boolean z = Y > 0;
        if (gj6Var.a0 != z) {
            gj6Var.a0 = z;
            gj6Var.f();
            qj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override // hra
    public final boolean Y() {
        return false;
    }

    @Override // hra
    public final gg9 d() {
        return this.a.R;
    }

    @Override // hra
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // hra
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // hra
    public final boolean t() {
        return true;
    }

    @Override // hra
    public final void K() {
    }
}
