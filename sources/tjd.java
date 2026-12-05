// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tjd extends zjd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ zjd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjd(zjd zjdVar, int i, int i2) {
        super((byte) 3);
        this.w = zjdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jhf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // hcd
    public final Object[] r() {
        return this.w.r();
    }

    @Override // hcd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // hcd
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // zjd, java.util.List
    /* renamed from: z */
    public final zjd subList(int i, int i2) {
        jhf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
