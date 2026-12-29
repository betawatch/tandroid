// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m9h extends s9h {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ s9h w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9h(s9h s9hVar, int i, int i2) {
        super((byte) 5);
        this.w = s9hVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f9i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // o5g
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // o5g
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // o5g
    public final Object[] x() {
        return this.w.x();
    }

    @Override // s9h, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final s9h subList(int i, int i2) {
        f9i.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
