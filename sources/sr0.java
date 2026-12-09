// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class sr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = bkc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(bm.V2(kh6.a0(null, null, 2131753038, r)), null).j();
            return;
        }
        String M0 = kh6.M0(2131753037, null);
        String M02 = kh6.M0(2131748912, null);
        rr0 rr0Var = new rr0(i, user, (byte) 0);
        d25 d25Var = d25.o2;
        z15 z15Var = new z15();
        z15Var.a = M0;
        z15Var.b = M02;
        z15Var.c = rr0Var;
        d25.Z0(eVar, false, null, z15Var);
    }
}
