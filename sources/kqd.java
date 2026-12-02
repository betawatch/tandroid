// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kqd extends pqd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ pqd e;

    public kqd(pqd pqdVar, int i, int i2) {
        this.e = pqdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rbf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ypd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // ypd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // ypd
    public final boolean l() {
        return true;
    }

    @Override // ypd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // pqd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final pqd subList(int i, int i2) {
        rbf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
