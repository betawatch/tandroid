// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gzd extends nzd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ nzd e;

    public gzd(nzd nzdVar, int i, int i2) {
        this.e = nzdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l9f.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // azd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // azd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // azd
    public final Object[] l() {
        return this.e.l();
    }

    @Override // nzd, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final nzd subList(int i, int i2) {
        l9f.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
