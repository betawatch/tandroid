// default package

import android.location.Location;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o37 implements gba {
    public final /* synthetic */ x37 a;

    public o37(x37 x37Var) {
        this.a = x37Var;
    }

    @Override // gba
    public final void L() {
        this.a.Q();
    }

    @Override // gba
    public final void P(Location location) {
        x37 x37Var = this.a;
        TLRPC.User user = x37Var.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        x37Var.A0 = location;
        x37Var.T(true, user, x37Var.s0, "");
    }
}
