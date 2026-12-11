// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class shd extends thd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ thd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public shd(thd thdVar, int i, int i2) {
        super((byte) 1);
        this.w = thdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ycf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // zcd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // zcd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // zcd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // thd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final thd subList(int i, int i2) {
        ycf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
