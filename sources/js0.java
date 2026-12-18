// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class js0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = muc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            d51.b0(eVar).t(cm.V2(on6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = on6.M0(2131753038, null);
        String M02 = on6.M0(2131748859, null);
        is0 is0Var = new is0(i, user, (byte) 0);
        y65 y65Var = y65.r2;
        u65 u65Var = new u65();
        u65Var.a = M0;
        u65Var.b = M02;
        u65Var.c = is0Var;
        y65.a1(eVar, false, null, u65Var);
    }
}
