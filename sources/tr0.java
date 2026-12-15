// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = rlc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(bm.V2(hi6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = hi6.M0(2131753038, null);
        String M02 = hi6.M0(2131748895, null);
        sr0 sr0Var = new sr0(i, user, (byte) 0);
        t25 t25Var = t25.o2;
        p25 p25Var = new p25();
        p25Var.a = M0;
        p25Var.b = M02;
        p25Var.c = sr0Var;
        t25.Z0(eVar, false, null, p25Var);
    }
}
