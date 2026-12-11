// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gvd extends nvd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ nvd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gvd(nvd nvdVar, int i, int i2) {
        super((byte) 4);
        this.w = nvdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // zcd
    public final int q() {
        return this.w.s() + this.r + this.s;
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override // nvd, java.util.List
    /* renamed from: z */
    public final nvd subList(int i, int i2) {
        hef.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
