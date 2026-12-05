// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bhd extends chd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ chd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhd(chd chdVar, int i, int i2) {
        super((byte) 1);
        this.w = chdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dcf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // hcd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // hcd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // hcd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // chd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final chd subList(int i, int i2) {
        dcf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
