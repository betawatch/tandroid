// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nud extends oud {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ oud w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nud(oud oudVar, int i, int i2) {
        super((byte) 1);
        this.w = oudVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lqf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // qpd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // qpd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // qpd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // oud, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final oud subList(int i, int i2) {
        lqf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
