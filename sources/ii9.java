// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ii9 extends iv5 {
    public final transient av5 d;
    public final transient ji9 e;

    public ii9(av5 av5Var, ji9 ji9Var) {
        this.d = av5Var;
        this.e = ji9Var;
    }

    @Override // qu5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // iv5, qu5
    public final wu5 h() {
        return this.e;
    }

    @Override // qu5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // qu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final ujc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
