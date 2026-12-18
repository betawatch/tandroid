// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qwd extends ywd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ywd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwd(ywd ywdVar, int i, int i2) {
        super((byte) 2);
        this.w = ywdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qwf.a(i, this.s);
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override // ywd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ywd subList(int i, int i2) {
        qwf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
