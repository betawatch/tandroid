// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tgh extends zgh {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ zgh w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgh(zgh zghVar, int i, int i2) {
        super((byte) 5);
        this.w = zghVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dli.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // adg
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // adg
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // adg
    public final Object[] x() {
        return this.w.x();
    }

    @Override // zgh, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final zgh subList(int i, int i2) {
        dli.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
