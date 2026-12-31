// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class bei {
    public static final Object a(ky9 ky9Var, ky9 ky9Var2, vu4 vu4Var) {
        Object fq2Var;
        Object C;
        try {
            pef.a(2, vu4Var);
            fq2Var = vu4Var.invoke(ky9Var2, ky9Var);
        } catch (Throwable th) {
            fq2Var = new fq2(th, false);
        }
        dy2 dy2Var = dy2.a;
        if (fq2Var == dy2Var || (C = ky9Var.C(fq2Var)) == hog.b) {
            return dy2Var;
        }
        if (C instanceof fq2) {
            throw ((fq2) C).a;
        }
        return hog.a(C);
    }
}
