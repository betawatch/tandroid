// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class r3h {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(e eVar, int i, w8d w8dVar) {
        if (eVar == null || w8dVar == null) {
            return;
        }
        String r = hif.r(w8dVar);
        byte b = 0;
        Object[] objArr = 0;
        if (!w8dVar.bot || !w8dVar.bot_can_edit) {
            d41.b0(eVar).t(pm.X2(md6.a0(null, null, 2131753007, r)), null).j();
            return;
        }
        String M0 = md6.M0(2131753006, null);
        String M02 = md6.M0(2131748816, null);
        ur0 ur0Var = new ur0(i, w8dVar, b);
        mz4 mz4Var = mz4.r2;
        qg2 qg2Var = new qg2((byte) 18, (boolean) (objArr == true ? 1 : 0));
        qg2Var.b = M0;
        qg2Var.c = M02;
        qg2Var.d = ur0Var;
        mz4.b1(eVar, false, null, qg2Var);
    }
}
