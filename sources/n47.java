// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n47 implements jca {
    public final /* synthetic */ w47 a;

    public n47(w47 w47Var) {
        this.a = w47Var;
    }

    @Override // jca
    public final void R() {
        this.a.Q();
    }

    @Override // jca
    public final void V(Location location) {
        w47 w47Var = this.a;
        TLRPC.User user = w47Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        w47Var.A0 = location;
        w47Var.T(true, user, w47Var.s0, "");
    }
}
