// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n1g extends u1g {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ u1g e;

    public n1g(u1g u1gVar, int i, int i2) {
        this.e = u1gVar;
        this.c = i;
        this.d = i2;
    }

    @Override // h1g
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lch.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // h1g
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // h1g
    public final Object[] l() {
        return this.e.l();
    }

    @Override // u1g, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final u1g subList(int i, int i2) {
        lch.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
