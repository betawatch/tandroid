// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s87 implements lia {
    public final /* synthetic */ b97 a;

    public s87(b97 b97Var) {
        this.a = b97Var;
    }

    @Override // lia
    public final void R1(Location location) {
        b97 b97Var = this.a;
        TLRPC.User user = b97Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        b97Var.A0 = location;
        b97Var.T(true, user, b97Var.s0, "");
    }

    @Override // lia
    public final void z1() {
        this.a.Q();
    }
}
