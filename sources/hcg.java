// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hcg extends jcg {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ jcg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcg(jcg jcgVar, int i, int i2) {
        super((byte) 0);
        this.r = jcgVar;
        this.h = i;
        this.n = i2;
    }

    @Override // gbg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l8i.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // gbg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // gbg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // jcg, java.util.List
    /* renamed from: l */
    public final jcg subList(int i, int i2) {
        l8i.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
