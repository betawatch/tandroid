// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class np6 implements jza {
    public final /* synthetic */ vp6 a;

    public np6(vp6 vp6Var) {
        this.a = vp6Var;
    }

    @Override // jza
    public final void c0() {
        vp6 vp6Var = this.a;
        op6 op6Var = vp6Var.U0;
        int X = op6Var == null ? 0 : op6Var.X(8);
        vp6Var.V0.setText(oo6.G(X, "LocationStories", new Object[0]));
        lp6 lp6Var = vp6Var.T;
        boolean z = X > 0;
        if (lp6Var.d0 != z) {
            lp6Var.d0 = z;
            lp6Var.f();
            vp6Var.U.C0(0, an.M(200.0f), null);
        }
    }

    @Override // jza
    public final pn9 d() {
        return this.a.U;
    }

    @Override // jza
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // jza
    public final boolean f0() {
        return false;
    }

    @Override // jza
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // jza
    public final boolean v() {
        return true;
    }

    @Override // jza
    public final void M() {
    }
}
