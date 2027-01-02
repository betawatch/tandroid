// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cei {
    public static final Object a(long j, bt4 bt4Var, iw2 iw2Var) {
        Object jp2Var;
        Object C;
        if (j <= 0) {
            throw new uze("Timed out immediately", null);
        }
        vze vzeVar = new vze(j, iw2Var);
        r1i.c(vzeVar, true, new wp3(ath.b(vzeVar.e.getContext()).a(vzeVar.f, vzeVar, vzeVar.d)));
        try {
            oef.a(2, bt4Var);
            jp2Var = bt4Var.invoke(vzeVar, vzeVar);
        } catch (Throwable th) {
            jp2Var = new jp2(th, false);
        }
        Object obj = dx2.a;
        if (jp2Var == obj || (C = vzeVar.C(jp2Var)) == yng.b) {
            return obj;
        }
        if (C instanceof jp2) {
            Throwable th2 = ((jp2) C).a;
            if (!(th2 instanceof uze)) {
                throw th2;
            }
            if (((uze) th2).a != vzeVar) {
                throw th2;
            }
            if (jp2Var instanceof jp2) {
                throw ((jp2) jp2Var).a;
            }
        } else {
            jp2Var = yng.a(C);
        }
        return jp2Var;
    }
}
