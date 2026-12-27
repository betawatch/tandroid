// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pp6 implements i0b {
    public final /* synthetic */ xp6 a;

    public pp6(xp6 xp6Var) {
        this.a = xp6Var;
    }

    @Override // i0b
    public final void c0() {
        xp6 xp6Var = this.a;
        qp6 qp6Var = xp6Var.U0;
        int X = qp6Var == null ? 0 : qp6Var.X(8);
        xp6Var.V0.setText(qo6.G(X, "LocationStories", new Object[0]));
        np6 np6Var = xp6Var.T;
        boolean z = X > 0;
        if (np6Var.d0 != z) {
            np6Var.d0 = z;
            np6Var.f();
            xp6Var.U.C0(0, an.M(200.0f), null);
        }
    }

    @Override // i0b
    public final oo9 d() {
        return this.a.U;
    }

    @Override // i0b
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // i0b
    public final boolean f0() {
        return false;
    }

    @Override // i0b
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // i0b
    public final boolean v() {
        return true;
    }

    @Override // i0b
    public final void M() {
    }
}
