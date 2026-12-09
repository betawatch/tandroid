// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b16 extends z06 {
    public final j16 e;
    public final c16 f;
    public final wi2 h;
    public final Object n;

    public b16(j16 j16Var, c16 c16Var, wi2 wi2Var, Object obj) {
        this.e = j16Var;
        this.f = c16Var;
        this.h = wi2Var;
        this.n = obj;
    }

    @Override // z06
    public final boolean k() {
        return false;
    }

    @Override // z06
    public final void l(Throwable th) {
        wi2 wi2Var = this.h;
        wi2 E = j16.E(wi2Var);
        j16 j16Var = this.e;
        c16 c16Var = this.f;
        Object obj = this.n;
        if (E == null || !j16Var.O(c16Var, E, obj)) {
            c16Var.a.c(new zc6(2), 2);
            wi2 E2 = j16.E(wi2Var);
            if (E2 == null || !j16Var.O(c16Var, E2, obj)) {
                j16Var.f(j16Var.p(c16Var, obj));
            }
        }
    }
}
