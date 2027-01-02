// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ga9 extends jq5 {
    public final transient bq5 d;
    public final transient ha9 e;

    public ga9(bq5 bq5Var, ha9 ha9Var) {
        this.d = bq5Var;
        this.e = ha9Var;
    }

    @Override // jq5, tp5
    public final xp5 c() {
        return this.e;
    }

    @Override // tp5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // tp5
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // tp5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final ugf iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
