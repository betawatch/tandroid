// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q7e extends v7e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ v7e e;

    public q7e(v7e v7eVar, int i, int i2) {
        this.e = v7eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // e7e
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        otf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // e7e
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // e7e
    public final boolean l() {
        return true;
    }

    @Override // e7e
    public final Object[] m() {
        return this.e.m();
    }

    @Override // v7e, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final v7e subList(int i, int i2) {
        otf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
