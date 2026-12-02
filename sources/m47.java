// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
