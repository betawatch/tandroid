// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gfd extends hfd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ hfd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfd(hfd hfdVar, int i, int i2) {
        super((byte) 0);
        this.w = hfdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // efd
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // efd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // efd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // hfd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final hfd subList(int i, int i2) {
        yef.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
