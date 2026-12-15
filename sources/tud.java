// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tud extends yud {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ yud e;

    public tud(yud yudVar, int i, int i2) {
        this.e = yudVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ggf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // hud
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // hud
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // hud
    public final boolean l() {
        return true;
    }

    @Override // hud
    public final Object[] m() {
        return this.e.m();
    }

    @Override // yud, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final yud subList(int i, int i2) {
        ggf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
