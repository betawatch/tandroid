// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tyd extends azd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ azd e;

    public tyd(azd azdVar, int i, int i2) {
        this.e = azdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z8f.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // nyd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // nyd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // nyd
    public final Object[] l() {
        return this.e.l();
    }

    @Override // azd, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final azd subList(int i, int i2) {
        z8f.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
