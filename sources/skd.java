// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class skd extends ykd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ykd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skd(ykd ykdVar, int i, int i2) {
        super((byte) 3);
        this.w = ykdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kif.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // gdd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // gdd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // gdd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // ykd, java.util.List
    /* renamed from: z */
    public final ykd subList(int i, int i2) {
        kif.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
