// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dqh extends crh {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ crh r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqh(crh crhVar, int i, int i2) {
        super((byte) 3);
        this.r = crhVar;
        this.h = i;
        this.n = i2;
    }

    @Override // ykf
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qhh.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ykf
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // ykf
    public final Object[] k() {
        return this.r.k();
    }

    @Override // crh, java.util.List
    /* renamed from: l */
    public final crh subList(int i, int i2) {
        qhh.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
