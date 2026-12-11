// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kkd extends qkd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ qkd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(qkd qkdVar, int i, int i2) {
        super((byte) 3);
        this.w = qkdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        cif.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // zcd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // zcd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // zcd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // qkd, java.util.List
    /* renamed from: z */
    public final qkd subList(int i, int i2) {
        cif.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
