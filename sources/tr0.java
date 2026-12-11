// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = rjc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(am.V2(jh6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = jh6.M0(2131753038, null);
        String M02 = jh6.M0(2131748904, null);
        sr0 sr0Var = new sr0(i, user, (byte) 0);
        d25 d25Var = d25.o2;
        z15 z15Var = new z15();
        z15Var.a = M0;
        z15Var.b = M02;
        z15Var.c = sr0Var;
        d25.Z0(eVar, false, null, z15Var);
    }
}
