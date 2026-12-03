// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class o2e extends v2e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ v2e e;

    public o2e(v2e v2eVar, int i, int i2) {
        this.e = v2eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vcf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // i2e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // i2e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // i2e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // v2e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final v2e subList(int i, int i2) {
        vcf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
