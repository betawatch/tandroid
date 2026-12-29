// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mcg extends ucg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ucg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcg(ucg ucgVar, int i, int i2) {
        super((byte) 2);
        this.w = ucgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ndi.a(i, this.s);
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override // ucg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ucg subList(int i, int i2) {
        ndi.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
