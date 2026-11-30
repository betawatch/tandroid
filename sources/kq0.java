// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class kq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = cec.r(user);
        if (!user.bot || !user.bot_can_edit) {
            e31.b0(eVar).t(gl.T2(sc6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = sc6.M0(2131753036, null);
        String M02 = sc6.M0(2131748920, null);
        jq0 jq0Var = new jq0(i, user, (byte) 0);
        yx4 yx4Var = yx4.s2;
        ux4 ux4Var = new ux4();
        ux4Var.a = M0;
        ux4Var.b = M02;
        ux4Var.c = jq0Var;
        yx4.f1(eVar, false, null, ux4Var);
    }
}
