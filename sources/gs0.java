// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gs0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(e eVar, int i, k2d k2dVar) {
        if (eVar == null || k2dVar == null) {
            return;
        }
        String r = faf.r(k2dVar);
        byte b = 0;
        Object[] objArr = 0;
        if (!k2dVar.bot || !k2dVar.bot_can_edit) {
            v41.b0(eVar).t(nm.X2(fj6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = fj6.M0(2131753006, null);
        String M02 = fj6.M0(2131748816, null);
        fs0 fs0Var = new fs0(i, k2dVar, b);
        a45 a45Var = a45.r2;
        cl2 cl2Var = new cl2((byte) 14, (boolean) (objArr == true ? 1 : 0));
        cl2Var.c = M0;
        cl2Var.d = M02;
        cl2Var.b = fs0Var;
        a45.b1(eVar, false, null, cl2Var);
    }
}
