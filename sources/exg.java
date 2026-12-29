// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class exg extends lxg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ lxg e;

    public exg(lxg lxgVar, int i, int i2) {
        this.e = lxgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // ywg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m8i.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ywg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // ywg
    public final Object[] l() {
        return this.e.l();
    }

    @Override // lxg, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final lxg subList(int i, int i2) {
        m8i.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
