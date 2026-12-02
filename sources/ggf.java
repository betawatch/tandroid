// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
