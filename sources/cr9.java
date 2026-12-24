// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cr9 extends n16 {
    public final transient f16 d;
    public final transient dr9 e;

    public cr9(f16 f16Var, dr9 dr9Var) {
        this.d = f16Var;
        this.e = dr9Var;
    }

    @Override // n16, w06
    public final b16 c() {
        return this.e;
    }

    @Override // w06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // w06
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // w06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final fvc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
