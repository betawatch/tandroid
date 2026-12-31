// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sa6 {
    public static fv5 a(long j, Object obj) {
        fv5 fv5Var = (fv5) ehf.h(j, obj);
        if (((u3) fv5Var).a) {
            return fv5Var;
        }
        int size = fv5Var.size();
        r19 h = ((r19) fv5Var).h(size == 0 ? 10 : size << 1);
        ehf.o(j, obj, h);
        return h;
    }
}
