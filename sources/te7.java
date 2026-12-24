// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class te7 implements aqa {
    public final /* synthetic */ cf7 a;

    public te7(cf7 cf7Var) {
        this.a = cf7Var;
    }

    @Override // aqa
    public final void D1(Location location) {
        cf7 cf7Var = this.a;
        TLRPC.User user = cf7Var.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        cf7Var.D0 = location;
        cf7Var.T(true, user, cf7Var.v0, "");
    }

    @Override // aqa
    public final void n1() {
        this.a.Q();
    }
}
