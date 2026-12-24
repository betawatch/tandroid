// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pzd extends vzd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vzd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzd(vzd vzdVar, int i, int i2) {
        super((byte) 3);
        this.w = vzdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wyf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // esd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // esd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // esd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // vzd, java.util.List
    /* renamed from: z */
    public final vzd subList(int i, int i2) {
        wyf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
