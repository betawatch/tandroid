// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ng6 implements ina {
    public final /* synthetic */ vg6 a;

    public ng6(vg6 vg6Var) {
        this.a = vg6Var;
    }

    @Override // ina
    public final void W() {
        vg6 vg6Var = this.a;
        og6 og6Var = vg6Var.R0;
        int W = og6Var == null ? 0 : og6Var.W(8);
        vg6Var.S0.setText(pf6.G(W, "LocationStories", new Object[0]));
        lg6 lg6Var = vg6Var.Q;
        boolean z = W > 0;
        if (lg6Var.a0 != z) {
            lg6Var.a0 = z;
            lg6Var.f();
            vg6Var.R.A0(0, ol.M(200.0f), null);
        }
    }

    @Override // ina
    public final boolean Y() {
        return false;
    }

    @Override // ina
    public final mc9 e() {
        return this.a.R;
    }

    @Override // ina
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // ina
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // ina
    public final boolean u() {
        return true;
    }

    @Override // ina
    public final void K() {
    }
}
