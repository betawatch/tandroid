// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ted extends ued {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ued w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ted(ued uedVar, int i, int i2) {
        super((byte) 0);
        this.w = uedVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // red
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // red
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // red
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ued, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ued subList(int i, int i2) {
        kef.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
