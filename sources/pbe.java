// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pbe extends vbe {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vbe w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbe(vbe vbeVar, int i, int i2) {
        super((byte) 5);
        this.w = vbeVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        r9f.a(i, this.s);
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
    public final Object[] x() {
        return this.w.x();
    }

    @Override // vbe, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final vbe subList(int i, int i2) {
        r9f.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
