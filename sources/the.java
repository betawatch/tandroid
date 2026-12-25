// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class the {
    public static fk3 a(q23 q23Var, o15 o15Var) {
        fk3 fk3Var = new fk3(w1f.b(q23Var, t94.a), true);
        fk3Var.R(t23.a, fk3Var, o15Var);
        return fk3Var;
    }

    public static e9b b(q23 q23Var, o15 o15Var) {
        e9b e9bVar = new e9b(w1f.b(q23Var, t94.a), true);
        e9bVar.R(t23.a, e9bVar, o15Var);
        return e9bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(i23 i23Var, o15 o15Var, v13 v13Var) {
        Unsafe unsafe;
        long j;
        i23 context = v13Var.getContext();
        i23 plus = !((Boolean) i23Var.fold(Boolean.FALSE, new or2((byte) 2))).booleanValue() ? context.plus(i23Var) : w1f.a(context, i23Var, false);
        ief.a(plus);
        if (plus == context) {
            nba nbaVar = new nba(v13Var, plus);
            return ppf.a(nbaVar, nbaVar, o15Var);
        }
        xr5 xr5Var = xr5.a;
        if (n46.a(plus.get(xr5Var), context.get(xr5Var))) {
            vsc vscVar = new vsc(v13Var, plus);
            i23 i23Var2 = vscVar.d;
            Object c = y4e.c(i23Var2, null);
            try {
                return ppf.a(vscVar, vscVar, o15Var);
            } finally {
                y4e.a(i23Var2, c);
            }
        }
        tv3 tv3Var = new tv3(v13Var, plus);
        try {
            nrc.c(fdf.a(((ki0) o15Var).create(tv3Var, tv3Var)), etc.a);
            do {
                unsafe = ez.a;
                j = tv3.f;
                int intVolatile = unsafe.getIntVolatile(tv3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        qac.g("Already suspended");
                        return null;
                    }
                    Object a = w1e.a(tv3Var.v());
                    if (a instanceof pu2) {
                        throw ((pu2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(tv3Var, j, 0, 1));
            return r23.a;
        } catch (Throwable th) {
            tv3Var.resumeWith(new tu9(th));
            throw th;
        }
    }
}
