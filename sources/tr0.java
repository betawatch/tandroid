// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = tlc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            m41.b0(eVar).t(bm.V2(ii6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = ii6.M0(2131753038, null);
        String M02 = ii6.M0(2131748895, null);
        sr0 sr0Var = new sr0(i, user, (byte) 0);
        u25 u25Var = u25.o2;
        q25 q25Var = new q25();
        q25Var.a = M0;
        q25Var.b = M02;
        q25Var.c = sr0Var;
        u25.Z0(eVar, false, null, q25Var);
    }
}
