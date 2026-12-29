// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dk6 implements fra {
    public final /* synthetic */ lk6 a;

    public dk6(lk6 lk6Var) {
        this.a = lk6Var;
    }

    @Override // fra
    public final void d0() {
        lk6 lk6Var = this.a;
        ek6 ek6Var = lk6Var.U0;
        int Y = ek6Var == null ? 0 : ek6Var.Y(8);
        lk6Var.V0.setText(fj6.G(Y, "LocationStories", new Object[0]));
        ck6 ck6Var = lk6Var.T;
        boolean z = Y > 0;
        if (ck6Var.d0 != z) {
            ck6Var.d0 = z;
            ck6Var.f();
            lk6Var.U.C0(0, nm.M(200.0f), null);
        }
    }

    @Override // fra
    public final bxb e() {
        return null;
    }

    @Override // fra
    public final ch9 f() {
        return this.a.U;
    }

    @Override // fra
    public final boolean f0() {
        return false;
    }

    @Override // fra
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // fra
    public final boolean x() {
        return true;
    }

    @Override // fra
    public final void O() {
    }
}
