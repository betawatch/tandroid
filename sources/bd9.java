// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bd9 extends er5 {
    public final transient wq5 d;
    public final transient cd9 e;

    public bd9(wq5 wq5Var, cd9 cd9Var) {
        this.d = wq5Var;
        this.e = cd9Var;
    }

    @Override // mq5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // er5, mq5
    public final sq5 h() {
        return this.e;
    }

    @Override // mq5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // mq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final tdc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
