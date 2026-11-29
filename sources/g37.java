// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g37 implements faa {
    public final /* synthetic */ p37 a;

    public g37(p37 p37Var) {
        this.a = p37Var;
    }

    @Override // faa
    public final void L() {
        this.a.Q();
    }

    @Override // faa
    public final void O(Location location) {
        p37 p37Var = this.a;
        TLRPC.User user = p37Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        p37Var.A0 = location;
        p37Var.T(true, user, p37Var.s0, "");
    }
}
