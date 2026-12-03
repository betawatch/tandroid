// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h57 implements zca {
    public final /* synthetic */ q57 a;

    public h57(q57 q57Var) {
        this.a = q57Var;
    }

    @Override // zca
    public final void E() {
        this.a.Q();
    }

    @Override // zca
    public final void N(Location location) {
        q57 q57Var = this.a;
        TLRPC.User user = q57Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        q57Var.A0 = location;
        q57Var.T(true, user, q57Var.s0, "");
    }
}
