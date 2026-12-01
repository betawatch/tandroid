// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jpd extends opd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ opd e;

    public jpd(opd opdVar, int i, int i2) {
        this.e = opdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qaf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // xod
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // xod
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // xod
    public final boolean l() {
        return true;
    }

    @Override // xod
    public final Object[] m() {
        return this.e.m();
    }

    @Override // opd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final opd subList(int i, int i2) {
        qaf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
