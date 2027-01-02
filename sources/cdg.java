// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cdg extends ddg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ddg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdg(ddg ddgVar, int i, int i2) {
        super((byte) 0);
        this.w = ddgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // adg
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jgi.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // adg
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // adg
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ddg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ddg subList(int i, int i2) {
        jgi.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
