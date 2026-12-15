// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gj6 implements fra {
    public final /* synthetic */ oj6 a;

    public gj6(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override // fra
    public final void W() {
        oj6 oj6Var = this.a;
        hj6 hj6Var = oj6Var.R0;
        int Y = hj6Var == null ? 0 : hj6Var.Y(8);
        oj6Var.S0.setText(ii6.G(Y, "LocationStories", new Object[0]));
        ej6 ej6Var = oj6Var.Q;
        boolean z = Y > 0;
        if (ej6Var.a0 != z) {
            ej6Var.a0 = z;
            ej6Var.f();
            oj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override // fra
    public final boolean Y() {
        return false;
    }

    @Override // fra
    public final eg9 d() {
        return this.a.R;
    }

    @Override // fra
    public final TLRPC.Chat f() {
        return null;
    }

    @Override // fra
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override // fra
    public final boolean t() {
        return true;
    }

    @Override // fra
    public final void K() {
    }
}
