// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rud extends wud {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ wud e;

    public rud(wud wudVar, int i, int i2) {
        this.e = wudVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        egf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // fud
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // fud
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // fud
    public final boolean l() {
        return true;
    }

    @Override // fud
    public final Object[] m() {
        return this.e.m();
    }

    @Override // wud, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final wud subList(int i, int i2) {
        egf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
