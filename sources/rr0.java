// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class rr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = moc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            j41.b0(eVar).t(bm.W2(wi6.a0(null, null, 2131753039, r)), null).j();
            return;
        }
        String M0 = wi6.M0(2131753038, null);
        String M02 = wi6.M0(2131748846, null);
        qr0 qr0Var = new qr0(i, user, (byte) 0);
        e35 e35Var = e35.o2;
        a35 a35Var = new a35();
        a35Var.a = M0;
        a35Var.b = M02;
        a35Var.c = qr0Var;
        e35.b1(eVar, false, null, a35Var);
    }
}
