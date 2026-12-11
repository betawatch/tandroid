// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gh9 extends nu5 {
    public final transient fu5 d;
    public final transient hh9 e;

    public gh9(fu5 fu5Var, hh9 hh9Var) {
        this.d = fu5Var;
        this.e = hh9Var;
    }

    @Override // vt5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // nu5, vt5
    public final bu5 h() {
        return this.e;
    }

    @Override // vt5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // vt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final bic iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
