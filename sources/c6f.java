// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class c6f {
    public static final Object a(long j, hu4 hu4Var, dy2 dy2Var) {
        Object br2Var;
        Object C;
        if (j <= 0) {
            throw new pxb("Timed out immediately", null);
        }
        qxb qxbVar = new qxb(j, dy2Var);
        ewe.c(qxbVar, true, new mq3(zne.b(qxbVar.e.getContext()).a(qxbVar.f, qxbVar, qxbVar.d)));
        try {
            ucc.a(2, hu4Var);
            br2Var = hu4Var.invoke(qxbVar, qxbVar);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        Object obj = zy2.a;
        if (br2Var == obj || (C = qxbVar.C(br2Var)) == vkd.b) {
            return obj;
        }
        if (C instanceof br2) {
            Throwable th2 = ((br2) C).a;
            if (!(th2 instanceof pxb)) {
                throw th2;
            }
            if (((pxb) th2).a != qxbVar) {
                throw th2;
            }
            if (br2Var instanceof br2) {
                throw ((br2) br2Var).a;
            }
        } else {
            br2Var = vkd.a(C);
        }
        return br2Var;
    }
}
