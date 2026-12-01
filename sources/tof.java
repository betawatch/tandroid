// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tof extends rpf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ rpf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tof(rpf rpfVar, int i, int i2) {
        super((byte) 3);
        this.r = rpfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        odf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // jjd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // jjd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // jjd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // rpf, java.util.List
    /* renamed from: l */
    public final rpf subList(int i, int i2) {
        odf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
