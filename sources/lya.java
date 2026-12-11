// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lya implements dz2, a03 {
    public final dz2 a;
    public final qz2 b;

    public lya(dz2 dz2Var, qz2 qz2Var) {
        this.a = dz2Var;
        this.b = qz2Var;
    }

    @Override // a03
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.a;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    @Override // dz2
    public final qz2 getContext() {
        return this.b;
    }

    @Override // dz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
