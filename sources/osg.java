// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class osg extends tsg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ tsg e;

    public osg(tsg tsgVar, int i, int i2) {
        this.e = tsgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // csg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bgi.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // csg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // csg
    public final boolean l() {
        return true;
    }

    @Override // csg
    public final Object[] m() {
        return this.e.m();
    }

    @Override // tsg, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final tsg subList(int i, int i2) {
        bgi.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
