// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ge9 extends as5 {
    public final transient sr5 d;
    public final transient he9 e;

    public ge9(sr5 sr5Var, he9 he9Var) {
        this.d = sr5Var;
        this.e = he9Var;
    }

    @Override // ir5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // as5, ir5
    public final or5 h() {
        return this.e;
    }

    @Override // ir5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // ir5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final afc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
