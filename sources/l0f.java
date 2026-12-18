// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class l0f {
    public static final i13 a(i13 i13Var, i13 i13Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) i13Var.fold(bool, new nq2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) i13Var2.fold(bool, new nq2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return i13Var.plus(i13Var2);
        }
        nq2 nq2Var = new nq2((byte) 3);
        o84 o84Var = o84.a;
        i13 i13Var3 = (i13) i13Var.fold(o84Var, nq2Var);
        Object obj = i13Var2;
        if (booleanValue2) {
            obj = i13Var2.fold(o84Var, new nq2((byte) 4));
        }
        return i13Var3.plus((i13) obj);
    }

    public static final i13 b(q13 q13Var, i13 i13Var) {
        i13 a = a(q13Var.c(), i13Var, true);
        ih3 ih3Var = qu3.a;
        return (a == ih3Var || a.get(uq5.a) != null) ? a : a.plus(ih3Var);
    }

    public static final wrc c(v03 v03Var, i13 i13Var, Object obj) {
        wrc wrcVar = null;
        if ((v03Var instanceof s13) && i13Var.get(xrc.a) != null) {
            s13 s13Var = (s13) v03Var;
            while (true) {
                if ((s13Var instanceof ou3) || (s13Var = s13Var.getCallerFrame()) == null) {
                    break;
                }
                if (s13Var instanceof wrc) {
                    wrcVar = (wrc) s13Var;
                    break;
                }
            }
            if (wrcVar != null) {
                wrcVar.T(i13Var, obj);
            }
        }
        return wrcVar;
    }
}
