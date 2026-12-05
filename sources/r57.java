// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r57 implements gea {
    public final /* synthetic */ a67 a;

    public r57(a67 a67Var) {
        this.a = a67Var;
    }

    @Override // gea
    public final void L() {
        this.a.Q();
    }

    @Override // gea
    public final void O(Location location) {
        a67 a67Var = this.a;
        TLRPC.User user = a67Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        a67Var.A0 = location;
        a67Var.T(true, user, a67Var.s0, "");
    }
}
