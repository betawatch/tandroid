// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class fpe {
    public static final d03 a(d03 d03Var, d03 d03Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) d03Var.fold(bool, new jp2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) d03Var2.fold(bool, new jp2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return d03Var.plus(d03Var2);
        }
        jp2 jp2Var = new jp2((byte) 3);
        v54 v54Var = v54.a;
        d03 d03Var3 = (d03) d03Var.fold(v54Var, jp2Var);
        Object obj = d03Var2;
        if (booleanValue2) {
            obj = d03Var2.fold(v54Var, new jp2((byte) 4));
        }
        return d03Var3.plus((d03) obj);
    }

    public static final d03 b(l03 l03Var, d03 d03Var) {
        d03 a = a(l03Var.c(), d03Var, true);
        mf3 mf3Var = bs3.a;
        return (a == mf3Var || a.get(bm2.b) != null) ? a : a.plus(mf3Var);
    }

    public static final fjc c(qz2 qz2Var, d03 d03Var, Object obj) {
        fjc fjcVar = null;
        if ((qz2Var instanceof n03) && d03Var.get(gjc.a) != null) {
            n03 n03Var = (n03) qz2Var;
            while (true) {
                if ((n03Var instanceof zr3) || (n03Var = n03Var.getCallerFrame()) == null) {
                    break;
                }
                if (n03Var instanceof fjc) {
                    fjcVar = (fjc) n03Var;
                    break;
                }
            }
            if (fjcVar != null) {
                fjcVar.T(d03Var, obj);
            }
        }
        return fjcVar;
    }
}
