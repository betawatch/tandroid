// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oi9 extends nv5 {
    public final transient fv5 d;
    public final transient pi9 e;

    public oi9(fv5 fv5Var, pi9 pi9Var) {
        this.d = fv5Var;
        this.e = pi9Var;
    }

    @Override // vu5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // nv5, vu5
    public final bv5 h() {
        return this.e;
    }

    @Override // vu5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // vu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final fkc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
