// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fod extends kod {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ kod e;

    public fod(kod kodVar, int i, int i2) {
        this.e = kodVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        n9f.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // tnd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // tnd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // tnd
    public final boolean l() {
        return true;
    }

    @Override // tnd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // kod, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final kod subList(int i, int i2) {
        n9f.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
