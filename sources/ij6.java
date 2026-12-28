// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ij6 implements mpa {
    public final /* synthetic */ qj6 a;

    public ij6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override // mpa
    public final void d0() {
        qj6 qj6Var = this.a;
        jj6 jj6Var = qj6Var.U0;
        int Y = jj6Var == null ? 0 : jj6Var.Y(8);
        qj6Var.V0.setText(ki6.G(Y, "LocationStories", new Object[0]));
        hj6 hj6Var = qj6Var.T;
        boolean z = Y > 0;
        if (hj6Var.d0 != z) {
            hj6Var.d0 = z;
            hj6Var.f();
            qj6Var.U.C0(0, nm.M(200.0f), null);
        }
    }

    @Override // mpa
    public final tub e() {
        return null;
    }

    @Override // mpa
    public final kf9 f() {
        return this.a.U;
    }

    @Override // mpa
    public final boolean f0() {
        return false;
    }

    @Override // mpa
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // mpa
    public final boolean x() {
        return true;
    }

    @Override // mpa
    public final void O() {
    }
}
