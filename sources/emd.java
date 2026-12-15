// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class emd extends kmd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ kmd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emd(kmd kmdVar, int i, int i2) {
        super((byte) 3);
        this.w = kmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xjf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // red
    public final Object[] r() {
        return this.w.r();
    }

    @Override // red
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // red
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // kmd, java.util.List
    /* renamed from: z */
    public final kmd subList(int i, int i2) {
        xjf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
