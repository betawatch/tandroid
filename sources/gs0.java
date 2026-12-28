// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class gs0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(e eVar, int i, qzc qzcVar) {
        if (eVar == null || qzcVar == null) {
            return;
        }
        String r = n6f.r(qzcVar);
        byte b = 0;
        Object[] objArr = 0;
        if (!qzcVar.bot || !qzcVar.bot_can_edit) {
            u41.b0(eVar).t(nm.X2(ki6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = ki6.M0(2131753006, null);
        String M02 = ki6.M0(2131748816, null);
        fs0 fs0Var = new fs0(i, qzcVar, b);
        z35 z35Var = z35.r2;
        bl2 bl2Var = new bl2((byte) 14, (boolean) (objArr == true ? 1 : 0));
        bl2Var.c = M0;
        bl2Var.d = M02;
        bl2Var.b = fs0Var;
        z35.b1(eVar, false, null, bl2Var);
    }
}
