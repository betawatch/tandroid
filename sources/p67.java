// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p67 implements efa {
    public final /* synthetic */ y67 a;

    public p67(y67 y67Var) {
        this.a = y67Var;
    }

    @Override // efa
    public final void H() {
        this.a.Q();
    }

    @Override // efa
    public final void K(Location location) {
        y67 y67Var = this.a;
        TLRPC.User user = y67Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        y67Var.A0 = location;
        y67Var.T(true, user, y67Var.s0, "");
    }
}
