// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class otf extends vtf {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vtf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otf(vtf vtfVar, int i, int i2) {
        super((byte) 4);
        this.w = vtfVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gdh.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // kbf
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // kbf
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // kbf
    public final Object[] v() {
        return this.w.v();
    }

    @Override // vtf, java.util.List
    /* renamed from: z */
    public final vtf subList(int i, int i2) {
        gdh.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
