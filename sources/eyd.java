// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eyd extends jyd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ jyd e;

    public eyd(jyd jydVar, int i, int i2) {
        this.e = jydVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ojf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // sxd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // sxd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // sxd
    public final boolean l() {
        return true;
    }

    @Override // sxd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // jyd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final jyd subList(int i, int i2) {
        ojf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
