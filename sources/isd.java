// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class isd extends lsd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ lsd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isd(lsd lsdVar, int i, int i2) {
        super((byte) 1);
        this.r = lsdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qlf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // vod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // vod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // vod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // lsd, java.util.List
    /* renamed from: l */
    public final lsd subList(int i, int i2) {
        qlf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
