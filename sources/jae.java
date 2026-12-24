// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jae extends qae {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ qae e;

    public jae(qae qaeVar, int i, int i2) {
        this.e = qaeVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rkf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // dae
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // dae
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // dae
    public final Object[] l() {
        return this.e.l();
    }

    @Override // qae, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final qae subList(int i, int i2) {
        rkf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
