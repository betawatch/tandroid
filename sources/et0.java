// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class et0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = nee.r(user);
        if (!user.bot || !user.bot_can_edit) {
            w51.b0(eVar).t(an.X2(oo6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = oo6.M0(2131753006, null);
        String M02 = oo6.M0(2131748816, null);
        dt0 dt0Var = new dt0(i, user, (byte) 0);
        a85 a85Var = a85.r2;
        w75 w75Var = new w75();
        w75Var.a = M0;
        w75Var.b = M02;
        w75Var.c = dt0Var;
        a85.b1(eVar, false, null, w75Var);
    }
}
