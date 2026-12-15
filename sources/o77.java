// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o77 implements nga {
    public final /* synthetic */ x77 a;

    public o77(x77 x77Var) {
        this.a = x77Var;
    }

    @Override // nga
    public final void g1() {
        this.a.Q();
    }

    @Override // nga
    public final void q1(Location location) {
        x77 x77Var = this.a;
        TLRPC.User user = x77Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        x77Var.A0 = location;
        x77Var.T(true, user, x77Var.s0, "");
    }
}
