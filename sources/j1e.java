// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j1e extends l1e {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ l1e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1e(l1e l1eVar, int i, int i2) {
        super((byte) 0);
        this.r = l1eVar;
        this.h = i;
        this.n = i2;
    }

    @Override // i0e
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pvf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // i0e
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // i0e
    public final Object[] k() {
        return this.r.k();
    }

    @Override // l1e, java.util.List
    /* renamed from: l */
    public final l1e subList(int i, int i2) {
        pvf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
