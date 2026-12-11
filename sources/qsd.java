// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qsd extends vsd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ vsd e;

    public qsd(vsd vsdVar, int i, int i2) {
        this.e = vsdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bef.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // esd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // esd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // esd
    public final boolean l() {
        return true;
    }

    @Override // esd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // vsd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final vsd subList(int i, int i2) {
        bef.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
