// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qpd extends xpd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ xpd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpd(xpd xpdVar, int i, int i2) {
        super((byte) 4);
        this.w = xpdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m8f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // k7d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // k7d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // k7d
    public final Object[] v() {
        return this.w.v();
    }

    @Override // xpd, java.util.List
    /* renamed from: z */
    public final xpd subList(int i, int i2) {
        m8f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
