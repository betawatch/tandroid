// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kw3 implements i13 {
    public final /* synthetic */ i13 a;
    public final Throwable b;

    public kw3(i13 i13Var, Throwable th) {
        this.a = i13Var;
        this.b = th;
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        return this.a.fold(obj, l05Var);
    }

    @Override // i13
    public final g13 get(h13 h13Var) {
        return this.a.get(h13Var);
    }

    @Override // i13
    public final i13 minusKey(h13 h13Var) {
        return this.a.minusKey(h13Var);
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        return this.a.plus(i13Var);
    }
}
