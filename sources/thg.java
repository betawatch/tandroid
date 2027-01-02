// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class thg extends uhg {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ uhg w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thg(uhg uhgVar, int i, int i2) {
        super((byte) 1);
        this.w = uhgVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wgi.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // adg
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // adg
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // adg
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // uhg, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final uhg subList(int i, int i2) {
        wgi.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
