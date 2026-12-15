// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class efd extends ffd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ffd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efd(ffd ffdVar, int i, int i2) {
        super((byte) 0);
        this.w = ffdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // cfd
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // cfd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // cfd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ffd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ffd subList(int i, int i2) {
        wef.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
