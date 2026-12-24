// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sme extends yme {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ yme w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sme(yme ymeVar, int i, int i2) {
        super((byte) 5);
        this.w = ymeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ykf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // oid
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // oid
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // oid
    public final Object[] x() {
        return this.w.x();
    }

    @Override // yme, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final yme subList(int i, int i2) {
        ykf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
