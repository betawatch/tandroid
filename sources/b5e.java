// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b5e extends g5e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ g5e e;

    public b5e(g5e g5eVar, int i, int i2) {
        this.e = g5eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // p4e
    public final int g() {
        return this.e.j() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        brf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // p4e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // p4e
    public final boolean l() {
        return true;
    }

    @Override // p4e
    public final Object[] m() {
        return this.e.m();
    }

    @Override // g5e, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final g5e subList(int i, int i2) {
        brf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
