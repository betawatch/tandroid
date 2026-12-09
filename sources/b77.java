// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b77 implements mfa {
    public final /* synthetic */ k77 a;

    public b77(k77 k77Var) {
        this.a = k77Var;
    }

    @Override // mfa
    public final void M() {
        this.a.Q();
    }

    @Override // mfa
    public final void S(Location location) {
        k77 k77Var = this.a;
        TLRPC.User user = k77Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        k77Var.A0 = location;
        k77Var.T(true, user, k77Var.s0, "");
    }
}
