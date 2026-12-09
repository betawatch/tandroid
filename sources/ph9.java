// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ph9 extends ou5 {
    public final transient gu5 d;
    public final transient qh9 e;

    public ph9(gu5 gu5Var, qh9 qh9Var) {
        this.d = gu5Var;
        this.e = qh9Var;
    }

    @Override // wt5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // ou5, wt5
    public final cu5 h() {
        return this.e;
    }

    @Override // wt5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // wt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final lic iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
