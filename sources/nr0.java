// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class nr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = ijc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            h41.b0(eVar).t(ul.U2(fg6.a0(null, null, 2131753038, r)), null).j();
            return;
        }
        String M0 = fg6.M0(2131753037, null);
        String M02 = fg6.M0(2131748921, null);
        mr0 mr0Var = new mr0(i, user, (byte) 0);
        z05 z05Var = z05.o2;
        v05 v05Var = new v05();
        v05Var.a = M0;
        v05Var.b = M02;
        v05Var.c = mr0Var;
        z05.Z0(eVar, false, null, v05Var);
    }
}
