// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ijd extends qjd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ qjd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijd(qjd qjdVar, int i, int i2) {
        super((byte) 2);
        this.w = qjdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rif.a(i, this.s);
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override // qjd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final qjd subList(int i, int i2) {
        rif.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
