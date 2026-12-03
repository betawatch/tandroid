// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f57 implements yca {
    public final /* synthetic */ o57 a;

    public f57(o57 o57Var) {
        this.a = o57Var;
    }

    @Override // yca
    public final void E() {
        this.a.Q();
    }

    @Override // yca
    public final void N(Location location) {
        o57 o57Var = this.a;
        TLRPC.User user = o57Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        o57Var.A0 = location;
        o57Var.T(true, user, o57Var.s0, "");
    }
}
