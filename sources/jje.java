// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jje extends pje {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ pje w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jje(pje pjeVar, int i, int i2) {
        super((byte) 5);
        this.w = pjeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        shf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // efd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // efd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // efd
    public final Object[] x() {
        return this.w.x();
    }

    @Override // pje, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final pje subList(int i, int i2) {
        shf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
