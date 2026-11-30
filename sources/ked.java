// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ked extends qed {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ qed w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ked(qed qedVar, int i, int i2) {
        super((byte) 3);
        this.w = qedVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        sbf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // y6d
    public final Object[] r() {
        return this.w.r();
    }

    @Override // y6d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // y6d
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // qed, java.util.List
    /* renamed from: z */
    public final qed subList(int i, int i2) {
        sbf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
