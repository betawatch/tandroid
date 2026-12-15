// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class esd extends hsd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ hsd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esd(hsd hsdVar, int i, int i2) {
        super((byte) 1);
        this.r = hsdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mlf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // rod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // rod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // rod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // hsd, java.util.List
    /* renamed from: l */
    public final hsd subList(int i, int i2) {
        mlf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
