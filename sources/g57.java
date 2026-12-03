// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
