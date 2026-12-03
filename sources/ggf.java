// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ggf extends oif {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ oif r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggf(oif oifVar, int i, int i2) {
        super((byte) 2);
        this.r = oifVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        edf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // jkd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // jkd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // jkd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // oif, java.util.List
    /* renamed from: l */
    public final oif subList(int i, int i2) {
        edf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
