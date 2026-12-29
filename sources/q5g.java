// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q5g extends r5g {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ r5g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5g(r5g r5gVar, int i, int i2) {
        super((byte) 0);
        this.w = r5gVar;
        this.r = i;
        this.s = i2;
    }

    @Override // o5g
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p6i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // o5g
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // o5g
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // r5g, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final r5g subList(int i, int i2) {
        p6i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
