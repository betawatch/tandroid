// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jqd extends oqd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ oqd e;

    public jqd(oqd oqdVar, int i, int i2) {
        this.e = oqdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qbf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // xpd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // xpd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // xpd
    public final boolean l() {
        return true;
    }

    @Override // xpd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // oqd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final oqd subList(int i, int i2) {
        qbf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
