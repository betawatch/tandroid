// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cs3 implements qy2 {
    public final /* synthetic */ qy2 a;
    public final Throwable b;

    public cs3(qy2 qy2Var, Throwable th) {
        this.a = qy2Var;
        this.b = th;
    }

    @Override // qy2
    public final Object fold(Object obj, hu4 hu4Var) {
        return this.a.fold(obj, hu4Var);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return this.a.get(py2Var);
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return this.a.minusKey(py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return this.a.plus(qy2Var);
    }
}
