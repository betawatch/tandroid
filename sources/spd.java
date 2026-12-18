// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class spd extends tpd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ tpd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spd(tpd tpdVar, int i, int i2) {
        super((byte) 0);
        this.w = tpdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // qpd
    public final int g() {
        return this.w.j() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tpf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // qpd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // qpd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // tpd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final tpd subList(int i, int i2) {
        tpf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
