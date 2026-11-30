// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m27 implements aaa {
    public final /* synthetic */ v27 a;

    public m27(v27 v27Var) {
        this.a = v27Var;
    }

    @Override // aaa
    public final void O() {
        this.a.Q();
    }

    @Override // aaa
    public final void T(Location location) {
        v27 v27Var = this.a;
        TLRPC.User user = v27Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        v27Var.A0 = location;
        v27Var.T(true, user, v27Var.s0, "");
    }
}
