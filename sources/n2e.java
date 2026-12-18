// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n2e extends q2e {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ q2e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2e(q2e q2eVar, int i, int i2) {
        super((byte) 1);
        this.r = q2eVar;
        this.h = i;
        this.n = i2;
    }

    @Override // dzd
    public final int g() {
        return this.r.j() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pwf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // dzd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // dzd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // q2e, java.util.List
    /* renamed from: l */
    public final q2e subList(int i, int i2) {
        pwf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
