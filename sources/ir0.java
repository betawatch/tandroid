// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class ir0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = mhc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            c41.b0(eVar).t(pl.U2(qf6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = qf6.M0(2131753036, null);
        String M02 = qf6.M0(2131748920, null);
        hr0 hr0Var = new hr0(i, user, (byte) 0);
        l05 l05Var = l05.o2;
        h05 h05Var = new h05();
        h05Var.a = M0;
        h05Var.b = M02;
        h05Var.c = hr0Var;
        l05.Z0(eVar, false, null, h05Var);
    }
}
