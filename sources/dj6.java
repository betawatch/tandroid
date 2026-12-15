// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dj6 implements ara {
    public final /* synthetic */ lj6 a;

    public dj6(lj6 lj6Var) {
        this.a = lj6Var;
    }

    @Override // ara
    public final void W() {
        lj6 lj6Var = this.a;
        ej6 ej6Var = lj6Var.R0;
        int Y = ej6Var == null ? 0 : ej6Var.Y(8);
        lj6Var.S0.setText(fi6.G(Y, "LocationStories", new Object[0]));
        bj6 bj6Var = lj6Var.Q;
        boolean z = Y > 0;
        if (bj6Var.a0 != z) {
            bj6Var.a0 = z;
            bj6Var.f();
            lj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override // ara
    public final boolean Y() {
        return false;
    }

    @Override // ara
    public final ag9 d() {
        return this.a.R;
    }

    @Override // ara
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // ara
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // ara
    public final boolean t() {
        return true;
    }

    @Override // ara
    public final void K() {
    }
}
