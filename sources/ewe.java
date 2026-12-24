// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ewe extends kwe {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ kwe w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewe(kwe kweVar, int i, int i2) {
        super((byte) 5);
        this.w = kweVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xuf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // esd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // esd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // esd
    public final Object[] x() {
        return this.w.x();
    }

    @Override // kwe, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final kwe subList(int i, int i2) {
        xuf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
