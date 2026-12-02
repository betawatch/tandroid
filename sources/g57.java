// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g57 implements zca {
    public final /* synthetic */ p57 a;

    public g57(p57 p57Var) {
        this.a = p57Var;
    }

    @Override // zca
    public final void E() {
        this.a.Q();
    }

    @Override // zca
    public final void N(Location location) {
        p57 p57Var = this.a;
        TLRPC.User user = p57Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        p57Var.A0 = location;
        p57Var.T(true, user, p57Var.s0, "");
    }
}
