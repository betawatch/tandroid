// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fid extends lid {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ lid w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fid(lid lidVar, int i, int i2) {
        super((byte) 3);
        this.w = lidVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // tad
    public final Object[] r() {
        return this.w.r();
    }

    @Override // tad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // tad
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // lid, java.util.List
    /* renamed from: z */
    public final lid subList(int i, int i2) {
        rff.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
