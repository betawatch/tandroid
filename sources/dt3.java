// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dt3 implements qz2 {
    public final /* synthetic */ qz2 a;
    public final Throwable b;

    public dt3(qz2 qz2Var, Throwable th) {
        this.a = qz2Var;
        this.b = th;
    }

    @Override // qz2
    public final Object fold(Object obj, rv4 rv4Var) {
        return this.a.fold(obj, rv4Var);
    }

    @Override // qz2
    public final oz2 get(pz2 pz2Var) {
        return this.a.get(pz2Var);
    }

    @Override // qz2
    public final qz2 minusKey(pz2 pz2Var) {
        return this.a.minusKey(pz2Var);
    }

    @Override // qz2
    public final qz2 plus(qz2 qz2Var) {
        return this.a.plus(qz2Var);
    }
}
