// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b7e extends i7e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ i7e e;

    public b7e(i7e i7eVar, int i, int i2) {
        this.e = i7eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lhf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // v6e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // v6e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // v6e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // i7e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final i7e subList(int i, int i2) {
        lhf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
