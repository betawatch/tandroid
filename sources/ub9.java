// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ub9 extends aq5 {
    public final transient sp5 d;
    public final transient vb9 e;

    public ub9(sp5 sp5Var, vb9 vb9Var) {
        this.d = sp5Var;
        this.e = vb9Var;
    }

    @Override // ip5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // aq5, ip5
    public final op5 h() {
        return this.e;
    }

    @Override // ip5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // ip5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final mcc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
