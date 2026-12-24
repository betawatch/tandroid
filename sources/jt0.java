// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class jt0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = uwc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            d61.b0(eVar).t(cn.W2(xo6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = xo6.M0(2131753006, null);
        String M02 = xo6.M0(2131748813, null);
        it0 it0Var = new it0(i, user, (byte) 0);
        g85 g85Var = g85.r2;
        c85 c85Var = new c85();
        c85Var.a = M0;
        c85Var.b = M02;
        c85Var.c = it0Var;
        g85.b1(eVar, false, null, c85Var);
    }
}
