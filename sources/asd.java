// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class asd extends hsd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ hsd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asd(hsd hsdVar, int i, int i2) {
        super((byte) 4);
        this.w = hsdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yaf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u9d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // u9d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // u9d
    public final Object[] v() {
        return this.w.v();
    }

    @Override // hsd, java.util.List
    /* renamed from: z */
    public final hsd subList(int i, int i2) {
        yaf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
