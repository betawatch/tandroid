// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ir0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = bjc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            c41.b0(eVar).t(pl.U2(ag6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = ag6.M0(2131753036, null);
        String M02 = ag6.M0(2131748920, null);
        hr0 hr0Var = new hr0(i, user, (byte) 0);
        t05 t05Var = t05.o2;
        p05 p05Var = new p05();
        p05Var.a = M0;
        p05Var.b = M02;
        p05Var.c = hr0Var;
        t05.Z0(eVar, false, null, p05Var);
    }
}
