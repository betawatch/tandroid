// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class hr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = lhc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            b41.b0(eVar).t(ol.T2(of6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = of6.M0(2131753036, null);
        String M02 = of6.M0(2131748920, null);
        gr0 gr0Var = new gr0(i, user, (byte) 0);
        j05 j05Var = j05.o2;
        f05 f05Var = new f05();
        f05Var.a = M0;
        f05Var.b = M02;
        f05Var.c = gr0Var;
        j05.Z0(eVar, false, null, f05Var);
    }
}
