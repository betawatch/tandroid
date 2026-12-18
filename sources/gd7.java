// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gd7 implements joa {
    public final /* synthetic */ pd7 a;

    public gd7(pd7 pd7Var) {
        this.a = pd7Var;
    }

    @Override // joa
    public final void K0(Location location) {
        pd7 pd7Var = this.a;
        TLRPC.User user = pd7Var.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        pd7Var.D0 = location;
        pd7Var.T(true, user, pd7Var.v0, "");
    }

    @Override // joa
    public final void z0() {
        this.a.Q();
    }
}
