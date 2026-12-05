// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mge extends sge {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ sge w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mge(sge sgeVar, int i, int i2) {
        super((byte) 5);
        this.w = sgeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // hcd
    public final int q() {
        return this.w.s() + this.r + this.s;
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
    public final Object[] x() {
        return this.w.x();
    }

    @Override // sge, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final sge subList(int i, int i2) {
        tef.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
