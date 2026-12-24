// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nxf extends lyf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ lyf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nxf(lyf lyfVar, int i, int i2) {
        super((byte) 3);
        this.r = lyfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mmf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // dsd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // dsd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // dsd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // lyf, java.util.List
    /* renamed from: l */
    public final lyf subList(int i, int i2) {
        mmf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
