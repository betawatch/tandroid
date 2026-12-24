// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qid extends rid {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ rid w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qid(rid ridVar, int i, int i2) {
        super((byte) 0);
        this.w = ridVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        eif.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // oid
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // oid
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // oid
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // rid, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final rid subList(int i, int i2) {
        eif.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
