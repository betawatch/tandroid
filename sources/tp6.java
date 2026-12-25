// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tp6 implements qza {
    public final /* synthetic */ bq6 a;

    public tp6(bq6 bq6Var) {
        this.a = bq6Var;
    }

    @Override // qza
    public final void c0() {
        bq6 bq6Var = this.a;
        up6 up6Var = bq6Var.U0;
        int X = up6Var == null ? 0 : up6Var.X(8);
        bq6Var.V0.setText(uo6.G(X, "LocationStories", new Object[0]));
        rp6 rp6Var = bq6Var.T;
        boolean z = X > 0;
        if (rp6Var.d0 != z) {
            rp6Var.d0 = z;
            rp6Var.f();
            bq6Var.U.C0(0, cn.M(200.0f), null);
        }
    }

    @Override // qza
    public final un9 d() {
        return this.a.U;
    }

    @Override // qza
    public final TLRPC.Chat e() {
        return null;
    }

    @Override // qza
    public final boolean e0() {
        return false;
    }

    @Override // qza
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // qza
    public final boolean x() {
        return true;
    }

    @Override // qza
    public final void N() {
    }
}
