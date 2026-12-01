// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ugd extends chd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ chd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ugd(chd chdVar, int i, int i2) {
        super((byte) 2);
        this.w = chdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // t9d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // t9d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // t9d
    public final Object[] v() {
        return this.w.v();
    }

    @Override // chd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final chd subList(int i, int i2) {
        bff.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
