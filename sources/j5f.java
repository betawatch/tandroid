// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class j5f {
    public static final Object a(cx9 cx9Var, cx9 cx9Var2, kt4 kt4Var) {
        Object er2Var;
        Object C;
        try {
            tac.a(2, kt4Var);
            er2Var = kt4Var.invoke(cx9Var2, cx9Var);
        } catch (Throwable th) {
            er2Var = new er2(th, false);
        }
        bz2 bz2Var = bz2.a;
        if (er2Var == bz2Var || (C = cx9Var.C(er2Var)) == mid.b) {
            return bz2Var;
        }
        if (C instanceof er2) {
            throw ((er2) C).a;
        }
        return mid.a(C);
    }
}
