// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cq9 extends j16 {
    public final transient b16 d;
    public final transient dq9 e;

    public cq9(b16 b16Var, dq9 dq9Var) {
        this.d = b16Var;
        this.e = dq9Var;
    }

    @Override // j16, s06
    public final x06 c() {
        return this.e;
    }

    @Override // s06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // s06
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // s06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final wtc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
