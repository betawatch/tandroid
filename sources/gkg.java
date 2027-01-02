// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gkg extends mkg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ mkg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gkg(mkg mkgVar, int i, int i2) {
        super((byte) 3);
        this.w = mkgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ini.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // adg
    public final Object[] r() {
        return this.w.r();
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
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override // mkg, java.util.List
    /* renamed from: z */
    public final mkg subList(int i, int i2) {
        ini.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
