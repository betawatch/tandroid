// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class et0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = zfe.r(user);
        if (!user.bot || !user.bot_can_edit) {
            x51.b0(eVar).t(an.X2(qo6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = qo6.M0(2131753006, null);
        String M02 = qo6.M0(2131748816, null);
        dt0 dt0Var = new dt0(i, user, (byte) 0);
        b85 b85Var = b85.r2;
        x75 x75Var = new x75();
        x75Var.a = M0;
        x75Var.b = M02;
        x75Var.c = dt0Var;
        b85.b1(eVar, false, null, x75Var);
    }
}
