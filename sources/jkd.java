// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jkd extends lkd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ lkd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkd(lkd lkdVar, int i, int i2) {
        super((byte) 0);
        this.r = lkdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zcf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ijd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // ijd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // ijd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // lkd, java.util.List
    /* renamed from: l */
    public final lkd subList(int i, int i2) {
        zcf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
