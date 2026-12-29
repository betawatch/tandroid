// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jj9 extends rv5 {
    public final transient jv5 d;
    public final transient kj9 e;

    public jj9(jv5 jv5Var, kj9 kj9Var) {
        this.d = jv5Var;
        this.e = kj9Var;
    }

    @Override // rv5, av5
    public final fv5 c() {
        return this.e;
    }

    @Override // av5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // av5
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // av5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final s8f iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
