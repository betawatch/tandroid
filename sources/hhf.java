// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hhf extends nhf {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ nhf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhf(nhf nhfVar, int i, int i2) {
        super((byte) 3);
        this.w = nhfVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ugh.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // v9f
    public final Object[] r() {
        return this.w.r();
    }

    @Override // v9f
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // v9f
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // nhf, java.util.List
    /* renamed from: z */
    public final nhf subList(int i, int i2) {
        ugh.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
