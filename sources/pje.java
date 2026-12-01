// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class pje {
    public static final qy2 a(qy2 qy2Var, qy2 qy2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) qy2Var.fold(bool, new ao2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) qy2Var2.fold(bool, new ao2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return qy2Var.plus(qy2Var2);
        }
        ao2 ao2Var = new ao2((byte) 3);
        d44 d44Var = d44.a;
        qy2 qy2Var3 = (qy2) qy2Var.fold(d44Var, ao2Var);
        Object obj = qy2Var2;
        if (booleanValue2) {
            obj = qy2Var2.fold(d44Var, new ao2((byte) 4));
        }
        return qy2Var3.plus((qy2) obj);
    }

    public static final qy2 b(yy2 yy2Var, qy2 qy2Var) {
        qy2 a = a(yy2Var.c(), qy2Var, true);
        wd3 wd3Var = iq3.a;
        return (a == wd3Var || a.get(tk2.b) != null) ? a : a.plus(wd3Var);
    }

    public static final bec c(dy2 dy2Var, qy2 qy2Var, Object obj) {
        bec becVar = null;
        if ((dy2Var instanceof az2) && qy2Var.get(cec.a) != null) {
            az2 az2Var = (az2) dy2Var;
            while (true) {
                if ((az2Var instanceof gq3) || (az2Var = az2Var.getCallerFrame()) == null) {
                    break;
                }
                if (az2Var instanceof bec) {
                    becVar = (bec) az2Var;
                    break;
                }
            }
            if (becVar != null) {
                becVar.T(qy2Var, obj);
            }
        }
        return becVar;
    }
}
