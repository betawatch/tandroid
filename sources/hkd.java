// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hkd extends pkd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ pkd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hkd(pkd pkdVar, int i, int i2) {
        super((byte) 2);
        this.w = pkdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        sjf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // gdd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // gdd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // gdd
    public final Object[] v() {
        return this.w.v();
    }

    @Override // pkd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final pkd subList(int i, int i2) {
        sjf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
