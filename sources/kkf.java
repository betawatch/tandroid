// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kkf extends mkf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ mkf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkf(mkf mkfVar, int i, int i2) {
        super((byte) 0);
        this.r = mkfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // jjf
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yeh.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // jjf
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // jjf
    public final Object[] k() {
        return this.r.k();
    }

    @Override // mkf, java.util.List
    /* renamed from: l */
    public final mkf subList(int i, int i2) {
        yeh.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
