// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = klc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(bm.V2(fi6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = fi6.M0(2131753038, null);
        String M02 = fi6.M0(2131748895, null);
        sr0 sr0Var = new sr0(i, user, (byte) 0);
        r25 r25Var = r25.o2;
        n25 n25Var = new n25();
        n25Var.a = M0;
        n25Var.b = M02;
        n25Var.c = sr0Var;
        r25.Z0(eVar, false, null, n25Var);
    }
}
