// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ee7 implements apa {
    public final /* synthetic */ ne7 a;

    public ee7(ne7 ne7Var) {
        this.a = ne7Var;
    }

    @Override // apa
    public final void C1(Location location) {
        ne7 ne7Var = this.a;
        TLRPC.User user = ne7Var.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        ne7Var.D0 = location;
        ne7Var.T(true, user, ne7Var.v0, "");
    }

    @Override // apa
    public final void m1() {
        this.a.Q();
    }
}
