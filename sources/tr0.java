// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = wlc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(bm.V2(ki6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = ki6.M0(2131753038, null);
        String M02 = ki6.M0(2131748895, null);
        sr0 sr0Var = new sr0(i, user, (byte) 0);
        w25 w25Var = w25.o2;
        s25 s25Var = new s25();
        s25Var.a = M0;
        s25Var.b = M02;
        s25Var.c = sr0Var;
        w25.Z0(eVar, false, null, s25Var);
    }
}
