// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class qje {
    public static final qy2 a(qy2 qy2Var, qy2 qy2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) qy2Var.fold(bool, new ao2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) qy2Var2.fold(bool, new ao2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return qy2Var.plus(qy2Var2);
        }
        ao2 ao2Var = new ao2((byte) 3);
        c44 c44Var = c44.a;
        qy2 qy2Var3 = (qy2) qy2Var.fold(c44Var, ao2Var);
        Object obj = qy2Var2;
        if (booleanValue2) {
            obj = qy2Var2.fold(c44Var, new ao2((byte) 4));
        }
        return qy2Var3.plus((qy2) obj);
    }

    public static final qy2 b(yy2 yy2Var, qy2 qy2Var) {
        qy2 a = a(yy2Var.c(), qy2Var, true);
        wd3 wd3Var = hq3.a;
        return (a == wd3Var || a.get(tk2.b) != null) ? a : a.plus(wd3Var);
    }

    public static final dec c(dy2 dy2Var, qy2 qy2Var, Object obj) {
        dec decVar = null;
        if ((dy2Var instanceof az2) && qy2Var.get(eec.a) != null) {
            az2 az2Var = (az2) dy2Var;
            while (true) {
                if ((az2Var instanceof fq3) || (az2Var = az2Var.getCallerFrame()) == null) {
                    break;
                }
                if (az2Var instanceof dec) {
                    decVar = (dec) az2Var;
                    break;
                }
            }
            if (decVar != null) {
                decVar.T(qy2Var, obj);
            }
        }
        return decVar;
    }
}
