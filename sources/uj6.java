// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uj6 implements ata {
    public final /* synthetic */ ck6 a;

    public uj6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    @Override // ata
    public final void V() {
        ck6 ck6Var = this.a;
        vj6 vj6Var = ck6Var.R0;
        int X = vj6Var == null ? 0 : vj6Var.X(8);
        ck6Var.S0.setText(wi6.G(X, "LocationStories", new Object[0]));
        sj6 sj6Var = ck6Var.Q;
        boolean z = X > 0;
        if (sj6Var.a0 != z) {
            sj6Var.a0 = z;
            sj6Var.f();
            ck6Var.R.C0(0, bm.M(200.0f), null);
        }
    }

    @Override // ata
    public final boolean X() {
        return false;
    }

    @Override // ata
    public final bi9 e() {
        return this.a.R;
    }

    @Override // ata
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // ata
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // ata
    public final boolean u() {
        return true;
    }

    @Override // ata
    public final void J() {
    }
}
