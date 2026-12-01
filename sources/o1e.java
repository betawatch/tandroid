// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class o1e extends v1e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ v1e e;

    public o1e(v1e v1eVar, int i, int i2) {
        this.e = v1eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vbf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // i1e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // i1e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // i1e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // v1e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final v1e subList(int i, int i2) {
        vbf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
