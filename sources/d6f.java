// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class d6f {
    public static final Object a(long j, gu4 gu4Var, dy2 dy2Var) {
        Object br2Var;
        Object C;
        if (j <= 0) {
            throw new rxb("Timed out immediately", null);
        }
        sxb sxbVar = new sxb(j, dy2Var);
        fwe.c(sxbVar, true, new lq3(aoe.b(sxbVar.e.getContext()).a(sxbVar.f, sxbVar, sxbVar.d)));
        try {
            wcc.a(2, gu4Var);
            br2Var = gu4Var.invoke(sxbVar, sxbVar);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        Object obj = zy2.a;
        if (br2Var == obj || (C = sxbVar.C(br2Var)) == wkd.b) {
            return obj;
        }
        if (C instanceof br2) {
            Throwable th2 = ((br2) C).a;
            if (!(th2 instanceof rxb)) {
                throw th2;
            }
            if (((rxb) th2).a != sxbVar) {
                throw th2;
            }
            if (br2Var instanceof br2) {
                throw ((br2) br2Var).a;
            }
        } else {
            br2Var = wkd.a(C);
        }
        return br2Var;
    }
}
