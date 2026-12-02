// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class atd extends htd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ htd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atd(htd htdVar, int i, int i2) {
        super((byte) 4);
        this.w = htdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ybf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // tad
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // tad
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // tad
    public final Object[] v() {
        return this.w.v();
    }

    @Override // htd, java.util.List
    /* renamed from: z */
    public final htd subList(int i, int i2) {
        ybf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
