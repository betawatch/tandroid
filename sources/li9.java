// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class li9 extends kv5 {
    public final transient cv5 d;
    public final transient mi9 e;

    public li9(cv5 cv5Var, mi9 mi9Var) {
        this.d = cv5Var;
        this.e = mi9Var;
    }

    @Override // su5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // kv5, su5
    public final yu5 h() {
        return this.e;
    }

    @Override // su5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // su5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final bkc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
