// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class toe {
    public static final d03 a(d03 d03Var, d03 d03Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) d03Var.fold(bool, new jp2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) d03Var2.fold(bool, new jp2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return d03Var.plus(d03Var2);
        }
        jp2 jp2Var = new jp2((byte) 3);
        s54 s54Var = s54.a;
        d03 d03Var3 = (d03) d03Var.fold(s54Var, jp2Var);
        Object obj = d03Var2;
        if (booleanValue2) {
            obj = d03Var2.fold(s54Var, new jp2((byte) 4));
        }
        return d03Var3.plus((d03) obj);
    }

    public static final d03 b(l03 l03Var, d03 d03Var) {
        d03 a = a(l03Var.c(), d03Var, true);
        mf3 mf3Var = yr3.a;
        return (a == mf3Var || a.get(bm2.b) != null) ? a : a.plus(mf3Var);
    }

    public static final wic c(qz2 qz2Var, d03 d03Var, Object obj) {
        wic wicVar = null;
        if ((qz2Var instanceof n03) && d03Var.get(xic.a) != null) {
            n03 n03Var = (n03) qz2Var;
            while (true) {
                if ((n03Var instanceof wr3) || (n03Var = n03Var.getCallerFrame()) == null) {
                    break;
                }
                if (n03Var instanceof wic) {
                    wicVar = (wic) n03Var;
                    break;
                }
            }
            if (wicVar != null) {
                wicVar.T(d03Var, obj);
            }
        }
        return wicVar;
    }
}
