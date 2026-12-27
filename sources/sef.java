// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sef extends tef {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ tef w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sef(tef tefVar, int i, int i2) {
        super((byte) 1);
        this.w = tefVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wah.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // v9f
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // v9f
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // v9f
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // tef, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final tef subList(int i, int i2) {
        wah.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
