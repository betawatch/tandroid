// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class kq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = jfc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            e31.b0(eVar).t(hl.T2(xd6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = xd6.M0(2131753036, null);
        String M02 = xd6.M0(2131748920, null);
        jq0 jq0Var = new jq0(i, user, (byte) 0);
        ty4 ty4Var = ty4.s2;
        py4 py4Var = new py4();
        py4Var.a = M0;
        py4Var.b = M02;
        py4Var.c = jq0Var;
        ty4.f1(eVar, false, null, py4Var);
    }
}
