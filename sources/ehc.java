// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ehc implements oz2, pz2 {
    public static final ehc a = new ehc();

    @Override // qz2
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(obj, this);
    }

    @Override // qz2
    public final oz2 get(pz2 pz2Var) {
        return pme.a(this, pz2Var);
    }

    @Override // qz2
    public final qz2 minusKey(pz2 pz2Var) {
        return pme.b(this, pz2Var);
    }

    @Override // qz2
    public final qz2 plus(qz2 qz2Var) {
        return pme.c(this, qz2Var);
    }

    @Override // oz2
    public final pz2 getKey() {
        return this;
    }
}
