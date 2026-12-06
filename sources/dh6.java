// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dh6 implements dpa {
    public final /* synthetic */ lh6 a;

    public dh6(lh6 lh6Var) {
        this.a = lh6Var;
    }

    @Override // dpa
    public final void W() {
        lh6 lh6Var = this.a;
        eh6 eh6Var = lh6Var.R0;
        int Y = eh6Var == null ? 0 : eh6Var.Y(8);
        lh6Var.S0.setText(fg6.G(Y, "LocationStories", new Object[0]));
        bh6 bh6Var = lh6Var.Q;
        boolean z = Y > 0;
        if (bh6Var.a0 != z) {
            bh6Var.a0 = z;
            bh6Var.f();
            lh6Var.R.A0(0, ul.M(200.0f), null);
        }
    }

    @Override // dpa
    public final boolean Y() {
        return false;
    }

    @Override // dpa
    public final ce9 d() {
        return this.a.R;
    }

    @Override // dpa
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // dpa
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // dpa
    public final boolean v() {
        return true;
    }

    @Override // dpa
    public final void K() {
    }
}
