// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rh9 extends pv5 {
    public final transient hv5 d;
    public final transient sh9 e;

    public rh9(hv5 hv5Var, sh9 sh9Var) {
        this.d = hv5Var;
        this.e = sh9Var;
    }

    @Override // pv5, yu5
    public final dv5 c() {
        return this.e;
    }

    @Override // yu5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // yu5
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // yu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final b5f iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
