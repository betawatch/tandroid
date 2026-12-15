// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fje extends lje {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ lje w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fje(lje ljeVar, int i, int i2) {
        super((byte) 5);
        this.w = ljeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ohf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // afd
    public final int q() {
        return this.w.s() + this.r + this.s;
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
    public final Object[] x() {
        return this.w.x();
    }

    @Override // lje, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final lje subList(int i, int i2) {
        ohf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
