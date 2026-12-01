// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kpd extends ppd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ ppd e;

    public kpd(ppd ppdVar, int i, int i2) {
        this.e = ppdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        raf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // yod
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // yod
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // yod
    public final boolean l() {
        return true;
    }

    @Override // yod
    public final Object[] m() {
        return this.e.m();
    }

    @Override // ppd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ppd subList(int i, int i2) {
        raf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
