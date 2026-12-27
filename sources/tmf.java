// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tmf extends wmf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ wmf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmf(wmf wmfVar, int i, int i2) {
        super((byte) 1);
        this.r = wmfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // jjf
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ahh.a(i, this.n);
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

    @Override // wmf, java.util.List
    /* renamed from: l */
    public final wmf subList(int i, int i2) {
        ahh.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
