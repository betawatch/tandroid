// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c3g extends j3g {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ j3g e;

    public c3g(j3g j3gVar, int i, int i2) {
        this.e = j3gVar;
        this.c = i;
        this.d = i2;
    }

    @Override // w2g
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zdh.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // w2g
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // w2g
    public final Object[] l() {
        return this.e.l();
    }

    @Override // j3g, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final j3g subList(int i, int i2) {
        zdh.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
