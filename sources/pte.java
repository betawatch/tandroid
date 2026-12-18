// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pte extends vte {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pte(vte vteVar, int i, int i2) {
        super((byte) 5);
        this.w = vteVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ksf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // qpd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // qpd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // qpd
    public final Object[] x() {
        return this.w.x();
    }

    @Override // vte, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final vte subList(int i, int i2) {
        ksf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
