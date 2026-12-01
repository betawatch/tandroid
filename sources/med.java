// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class med extends ned {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ned w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public med(ned nedVar, int i, int i2) {
        super((byte) 1);
        this.w = nedVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m9f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // t9d
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // t9d
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // t9d
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ned, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ned subList(int i, int i2) {
        m9f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
