// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rkf extends zmf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ zmf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rkf(zmf zmfVar, int i, int i2) {
        super((byte) 2);
        this.r = zmfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        thf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // vod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // vod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // vod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // zmf, java.util.List
    /* renamed from: l */
    public final zmf subList(int i, int i2) {
        thf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
