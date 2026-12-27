// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class le7 implements spa {
    public final /* synthetic */ ue7 a;

    public le7(ue7 ue7Var) {
        this.a = ue7Var;
    }

    @Override // spa
    public final void G1(Location location) {
        ue7 ue7Var = this.a;
        TLRPC.User user = ue7Var.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        ue7Var.D0 = location;
        ue7Var.T(true, user, ue7Var.v0, "");
    }

    @Override // spa
    public final void q1() {
        this.a.Q();
    }
}
