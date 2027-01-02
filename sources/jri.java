// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jri extends hsi {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ hsi r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jri(hsi hsiVar, int i, int i2) {
        super((byte) 3);
        this.r = hsiVar;
        this.h = i;
        this.n = i2;
    }

    @Override // kmg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vmi.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // kmg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // kmg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // hsi, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final hsi subList(int i, int i2) {
        vmi.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
