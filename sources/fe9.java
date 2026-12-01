// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fe9 extends bs5 {
    public final transient tr5 d;
    public final transient ge9 e;

    public fe9(tr5 tr5Var, ge9 ge9Var) {
        this.d = tr5Var;
        this.e = ge9Var;
    }

    @Override // jr5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // bs5, jr5
    public final pr5 h() {
        return this.e;
    }

    @Override // jr5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // jr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final yec iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
