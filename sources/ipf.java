// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ipf extends npf {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ npf e;

    public ipf(npf npfVar, int i, int i2) {
        this.e = npfVar;
        this.c = i;
        this.d = i2;
    }

    @Override // wof
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nbh.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // wof
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // wof
    public final boolean l() {
        return true;
    }

    @Override // wof
    public final Object[] m() {
        return this.e.m();
    }

    @Override // npf, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final npf subList(int i, int i2) {
        nbh.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
