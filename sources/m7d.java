// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m7d extends n7d {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ n7d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7d(n7d n7dVar, int i, int i2) {
        super((byte) 0);
        this.w = n7dVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u6f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // k7d
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // k7d
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // k7d
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // n7d, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final n7d subList(int i, int i2) {
        u6f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
