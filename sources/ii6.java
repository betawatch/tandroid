// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ii6 implements ypa {
    public final /* synthetic */ qi6 a;

    public ii6(qi6 qi6Var) {
        this.a = qi6Var;
    }

    @Override // ypa
    public final void W() {
        qi6 qi6Var = this.a;
        ji6 ji6Var = qi6Var.R0;
        int Y = ji6Var == null ? 0 : ji6Var.Y(8);
        qi6Var.S0.setText(kh6.G(Y, "LocationStories", new Object[0]));
        gi6 gi6Var = qi6Var.Q;
        boolean z = Y > 0;
        if (gi6Var.a0 != z) {
            gi6Var.a0 = z;
            gi6Var.f();
            qi6Var.R.A0(0, bm.M(200.0f), null);
        }
    }

    @Override // ypa
    public final boolean Y() {
        return false;
    }

    @Override // ypa
    public final hf9 d() {
        return this.a.R;
    }

    @Override // ypa
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // ypa
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // ypa
    public final boolean v() {
        return true;
    }

    @Override // ypa
    public final void K() {
    }
}
