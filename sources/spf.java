// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class spf extends qqf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ qqf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spf(qqf qqfVar, int i, int i2) {
        super((byte) 3);
        this.r = qqfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nef.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ikd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // ikd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // ikd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // qqf, java.util.List
    /* renamed from: l */
    public final qqf subList(int i, int i2) {
        nef.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
