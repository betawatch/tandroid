// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gyd extends myd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ myd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gyd(myd mydVar, int i, int i2) {
        super((byte) 3);
        this.w = mydVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oxf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // vqd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // vqd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // vqd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // myd, java.util.List
    /* renamed from: z */
    public final myd subList(int i, int i2) {
        oxf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
