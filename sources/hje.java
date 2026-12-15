// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hje extends nje {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ nje w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hje(nje njeVar, int i, int i2) {
        super((byte) 5);
        this.w = njeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qhf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // cfd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // cfd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // cfd
    public final Object[] x() {
        return this.w.x();
    }

    @Override // nje, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final nje subList(int i, int i2) {
        qhf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
