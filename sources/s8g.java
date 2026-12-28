// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s8g extends a9g {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ a9g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8g(a9g a9gVar, int i, int i2) {
        super((byte) 2);
        this.w = a9gVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v9i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u1g
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // u1g
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // u1g
    public final Object[] v() {
        return this.w.v();
    }

    @Override // a9g, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final a9g subList(int i, int i2) {
        v9i.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
