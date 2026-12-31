// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gdg extends hdg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ hdg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdg(hdg hdgVar, int i, int i2) {
        super((byte) 0);
        this.w = hdgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // edg
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gfi.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // edg
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // edg
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // hdg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final hdg subList(int i, int i2) {
        gfi.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
