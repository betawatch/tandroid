// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class it0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = lvc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            b61.b0(eVar).t(cn.W2(uo6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = uo6.M0(2131753006, null);
        String M02 = uo6.M0(2131748816, null);
        ht0 ht0Var = new ht0(i, user, (byte) 0);
        e85 e85Var = e85.r2;
        a85 a85Var = new a85();
        a85Var.a = M0;
        a85Var.b = M02;
        a85Var.c = ht0Var;
        e85.b1(eVar, false, null, a85Var);
    }
}
