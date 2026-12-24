// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qvd extends tvd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ tvd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvd(tvd tvdVar, int i, int i2) {
        super((byte) 1);
        this.r = tvdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nof.b(i, this.n);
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

    @Override // tvd, java.util.List
    /* renamed from: l */
    public final tvd subList(int i, int i2) {
        nof.d(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
