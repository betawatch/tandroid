// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jag extends kag {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ kag w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jag(kag kagVar, int i, int i2) {
        super((byte) 1);
        this.w = kagVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v6i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // o5g
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // o5g
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // o5g
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // kag, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final kag subList(int i, int i2) {
        v6i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
