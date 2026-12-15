// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q77 implements pga {
    public final /* synthetic */ z77 a;

    public q77(z77 z77Var) {
        this.a = z77Var;
    }

    @Override // pga
    public final void g1() {
        this.a.Q();
    }

    @Override // pga
    public final void q1(Location location) {
        z77 z77Var = this.a;
        TLRPC.User user = z77Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        z77Var.A0 = location;
        z77Var.T(true, user, z77Var.s0, "");
    }
}
