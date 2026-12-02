// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nfd extends ofd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ofd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfd(ofd ofdVar, int i, int i2) {
        super((byte) 1);
        this.w = ofdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        naf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // tad
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // tad
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // tad
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ofd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ofd subList(int i, int i2) {
        naf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
