// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class thd extends bid {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ bid w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thd(bid bidVar, int i, int i2) {
        super((byte) 2);
        this.w = bidVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bgf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // sad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // sad
    public final Object[] v() {
        return this.w.v();
    }

    @Override // bid, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final bid subList(int i, int i2) {
        bgf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
