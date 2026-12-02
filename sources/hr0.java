// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class hr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = mhc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            b41.b0(eVar).t(ol.T2(pf6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = pf6.M0(2131753036, null);
        String M02 = pf6.M0(2131748920, null);
        gr0 gr0Var = new gr0(i, user, (byte) 0);
        k05 k05Var = k05.o2;
        g05 g05Var = new g05();
        g05Var.a = M0;
        g05Var.b = M02;
        g05Var.c = gr0Var;
        k05.Z0(eVar, false, null, g05Var);
    }
}
