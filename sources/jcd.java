// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jcd extends kcd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ kcd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcd(kcd kcdVar, int i, int i2) {
        super((byte) 0);
        this.w = kcdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ybf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // hcd
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // hcd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // hcd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // kcd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final kcd subList(int i, int i2) {
        ybf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
