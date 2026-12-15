// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mi9 extends lv5 {
    public final transient dv5 d;
    public final transient ni9 e;

    public mi9(dv5 dv5Var, ni9 ni9Var) {
        this.d = dv5Var;
        this.e = ni9Var;
    }

    @Override // tu5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // lv5, tu5
    public final zu5 h() {
        return this.e;
    }

    @Override // tu5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // tu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final dkc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
