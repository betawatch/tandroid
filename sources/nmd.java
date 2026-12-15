// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nmd extends tmd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ tmd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmd(tmd tmdVar, int i, int i2) {
        super((byte) 3);
        this.w = tmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hkf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // afd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // afd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // afd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // tmd, java.util.List
    /* renamed from: z */
    public final tmd subList(int i, int i2) {
        hkf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
