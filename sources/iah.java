// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class iah {
    public static final Object a(fca fcaVar, fca fcaVar2, k15 k15Var) {
        Object ju2Var;
        Object C;
        try {
            ace.a(2, k15Var);
            ju2Var = k15Var.invoke(fcaVar2, fcaVar);
        } catch (Throwable th) {
            ju2Var = new ju2(th, false);
        }
        l23 l23Var = l23.a;
        if (ju2Var == l23Var || (C = fcaVar.C(ju2Var)) == mmf.b) {
            return l23Var;
        }
        if (C instanceof ju2) {
            throw ((ju2) C).a;
        }
        return mmf.a(C);
    }
}
