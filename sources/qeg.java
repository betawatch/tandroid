// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qeg extends teg {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ teg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qeg(teg tegVar, int i, int i2) {
        super((byte) 1);
        this.r = tegVar;
        this.h = i;
        this.n = i2;
    }

    @Override // gbg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u9i.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // gbg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // gbg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // teg, java.util.List
    /* renamed from: l */
    public final teg subList(int i, int i2) {
        u9i.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
