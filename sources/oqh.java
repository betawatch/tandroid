// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class oqh {
    public static final uw2 a(uw2 uw2Var, uw2 uw2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) uw2Var.fold(bool, new km2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) uw2Var2.fold(bool, new km2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return uw2Var.plus(uw2Var2);
        }
        km2 km2Var = new km2((byte) 3);
        j24 j24Var = j24.a;
        uw2 uw2Var3 = (uw2) uw2Var.fold(j24Var, km2Var);
        Object obj = uw2Var2;
        if (booleanValue2) {
            obj = uw2Var2.fold(j24Var, new km2((byte) 4));
        }
        return uw2Var3.plus((uw2) obj);
    }

    public static final uw2 b(cx2 cx2Var, uw2 uw2Var) {
        uw2 a = a(cx2Var.c(), uw2Var, true);
        oc3 oc3Var = sp3.a;
        return (a == oc3Var || a.get(fh5.b) != null) ? a : a.plus(oc3Var);
    }

    public static final vff c(iw2 iw2Var, uw2 uw2Var, Object obj) {
        vff vffVar = null;
        if ((iw2Var instanceof ex2) && uw2Var.get(wff.a) != null) {
            ex2 ex2Var = (ex2) iw2Var;
            while (true) {
                if ((ex2Var instanceof qp3) || (ex2Var = ex2Var.getCallerFrame()) == null) {
                    break;
                }
                if (ex2Var instanceof vff) {
                    vffVar = (vff) ex2Var;
                    break;
                }
            }
            if (vffVar != null) {
                vffVar.T(uw2Var, obj);
            }
        }
        return vffVar;
    }
}
