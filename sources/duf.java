// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class duf extends bvf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ bvf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public duf(bvf bvfVar, int i, int i2) {
        super((byte) 3);
        this.r = bvfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ljf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // tod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // tod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // tod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // bvf, java.util.List
    /* renamed from: l */
    public final bvf subList(int i, int i2) {
        ljf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
