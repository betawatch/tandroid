// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jk9 extends xv5 {
    public final transient pv5 d;
    public final transient kk9 e;

    public jk9(pv5 pv5Var, kk9 kk9Var) {
        this.d = pv5Var;
        this.e = kk9Var;
    }

    @Override // xv5, fv5
    public final lv5 c() {
        return this.e;
    }

    @Override // fv5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // fv5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // fv5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xmc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
