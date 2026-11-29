// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ec9 extends wq5 {
    public final transient oq5 d;
    public final transient fc9 e;

    public ec9(oq5 oq5Var, fc9 fc9Var) {
        this.d = oq5Var;
        this.e = fc9Var;
    }

    @Override // eq5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // wq5, eq5
    public final kq5 h() {
        return this.e;
    }

    @Override // eq5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // eq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xcc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
