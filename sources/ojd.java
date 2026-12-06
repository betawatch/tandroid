// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ojd extends wjd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ wjd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojd(wjd wjdVar, int i, int i2) {
        super((byte) 2);
        this.w = wjdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xif.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // ncd
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // ncd
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ncd
    public final Object[] v() {
        return this.w.v();
    }

    @Override // wjd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final wjd subList(int i, int i2) {
        xif.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
