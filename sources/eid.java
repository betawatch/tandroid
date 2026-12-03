// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class eid extends kid {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ kid w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eid(kid kidVar, int i, int i2) {
        super((byte) 3);
        this.w = kidVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qff.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // kid, java.util.List
    /* renamed from: z */
    public final kid subList(int i, int i2) {
        qff.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
