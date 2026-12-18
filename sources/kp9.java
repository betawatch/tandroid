// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kp9 extends g06 {
    public final transient yz5 d;
    public final transient lp9 e;

    public kp9(yz5 yz5Var, lp9 lp9Var) {
        this.d = yz5Var;
        this.e = lp9Var;
    }

    @Override // pz5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // g06, pz5
    public final uz5 f() {
        return this.e;
    }

    @Override // pz5
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // pz5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xsc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
