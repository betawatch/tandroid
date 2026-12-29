// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fki extends dli {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ dli r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fki(dli dliVar, int i, int i2) {
        super((byte) 3);
        this.r = dliVar;
        this.h = i;
        this.n = i2;
    }

    @Override // afg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ici.a(i, this.n);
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

    @Override // dli, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final dli subList(int i, int i2) {
        ici.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
