// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lg9 extends kt5 {
    public final transient ct5 d;
    public final transient mg9 e;

    public lg9(ct5 ct5Var, mg9 mg9Var) {
        this.d = ct5Var;
        this.e = mg9Var;
    }

    @Override // ss5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // kt5, ss5
    public final ys5 h() {
        return this.e;
    }

    @Override // ss5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // ss5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final rhc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
