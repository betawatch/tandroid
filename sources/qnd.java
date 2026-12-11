// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qnd extends snd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ snd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qnd(snd sndVar, int i, int i2) {
        super((byte) 0);
        this.r = sndVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qgf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // pmd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // pmd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // pmd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // snd, java.util.List
    /* renamed from: l */
    public final snd subList(int i, int i2) {
        qgf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
