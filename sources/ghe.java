// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ghe extends nhe {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ nhe e;

    public ghe(nhe nheVar, int i, int i2) {
        this.e = nheVar;
        this.c = i;
        this.d = i2;
    }

    @Override // ahe
    public final int g() {
        return this.e.j() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bsf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ahe
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // ahe
    public final Object[] l() {
        return this.e.l();
    }

    @Override // nhe, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final nhe subList(int i, int i2) {
        bsf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
