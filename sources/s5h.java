// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s5h extends y5h {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ y5h w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5h(y5h y5hVar, int i, int i2) {
        super((byte) 5);
        this.w = y5hVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t5i.a(i, this.s);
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
    public final Object[] x() {
        return this.w.x();
    }

    @Override // y5h, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final y5h subList(int i, int i2) {
        t5i.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
