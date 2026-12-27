// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rgh extends yih {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ yih r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgh(yih yihVar, int i, int i2) {
        super((byte) 2);
        this.r = yihVar;
        this.h = i;
        this.n = i2;
    }

    @Override // ykf
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jeh.a(i, this.n);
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

    @Override // yih, java.util.List
    /* renamed from: l */
    public final yih subList(int i, int i2) {
        jeh.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
