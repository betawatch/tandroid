// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gsd extends jsd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ jsd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsd(jsd jsdVar, int i, int i2) {
        super((byte) 1);
        this.r = jsdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        olf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // tod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // tod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // tod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // jsd, java.util.List
    /* renamed from: l */
    public final jsd subList(int i, int i2) {
        olf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
