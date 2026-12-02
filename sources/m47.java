// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m47 implements kca {
    public final /* synthetic */ v47 a;

    public m47(v47 v47Var) {
        this.a = v47Var;
    }

    @Override // kca
    public final void R() {
        this.a.Q();
    }

    @Override // kca
    public final void V(Location location) {
        v47 v47Var = this.a;
        TLRPC.User user = v47Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        v47Var.A0 = location;
        v47Var.T(true, user, v47Var.s0, "");
    }
}
