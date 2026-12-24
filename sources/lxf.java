// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lxf extends szf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ szf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxf(szf szfVar, int i, int i2) {
        super((byte) 2);
        this.r = szfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // r1e
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yuf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // r1e
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // r1e
    public final Object[] k() {
        return this.r.k();
    }

    @Override // szf, java.util.List
    /* renamed from: l */
    public final szf subList(int i, int i2) {
        yuf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
