// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bgg extends dgg {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ dgg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgg(dgg dggVar, int i, int i2) {
        super((byte) 0);
        this.r = dggVar;
        this.h = i;
        this.n = i2;
    }

    @Override // afg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bci.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // afg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // afg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // dgg, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final dgg subList(int i, int i2) {
        bci.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
