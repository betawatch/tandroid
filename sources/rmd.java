// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rmd extends xmd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ xmd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmd(xmd xmdVar, int i, int i2) {
        super((byte) 3);
        this.w = xmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lkf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // efd
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // xmd, java.util.List
    /* renamed from: z */
    public final xmd subList(int i, int i2) {
        lkf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
