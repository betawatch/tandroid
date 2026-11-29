// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class kr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = nec.r(user);
        if (!user.bot || !user.bot_can_edit) {
            d41.b0(eVar).t(hm.S2(nd6.a0(null, null, 2131753013, r)), null).j();
            return;
        }
        String M0 = nd6.M0(2131753012, null);
        String M02 = nd6.M0(2131748896, null);
        jr0 jr0Var = new jr0(i, user, (byte) 0);
        uy4 uy4Var = uy4.s2;
        qy4 qy4Var = new qy4();
        qy4Var.a = M0;
        qy4Var.b = M02;
        qy4Var.c = jr0Var;
        uy4.f1(eVar, false, null, qy4Var);
    }
}
