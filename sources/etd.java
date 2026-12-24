// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class etd extends gtd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ gtd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etd(gtd gtdVar, int i, int i2) {
        super((byte) 0);
        this.r = gtdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        cmf.a(i, this.n);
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

    @Override // gtd, java.util.List
    /* renamed from: l */
    public final gtd subList(int i, int i2) {
        cmf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
