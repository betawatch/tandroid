// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bdd extends cdd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ cdd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bdd(cdd cddVar, int i, int i2) {
        super((byte) 0);
        this.w = cddVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qcf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // zcd
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // zcd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // zcd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // cdd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final cdd subList(int i, int i2) {
        qcf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
