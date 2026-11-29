// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class led extends ted {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ted w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public led(ted tedVar, int i, int i2) {
        super((byte) 2);
        this.w = tedVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ocf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // k7d
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // k7d
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // k7d
    public final Object[] v() {
        return this.w.v();
    }

    @Override // ted, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ted subList(int i, int i2) {
        ocf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
