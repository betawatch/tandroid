// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pmd extends vmd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vmd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pmd(vmd vmdVar, int i, int i2) {
        super((byte) 3);
        this.w = vmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jkf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // cfd
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // vmd, java.util.List
    /* renamed from: z */
    public final vmd subList(int i, int i2) {
        jkf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
