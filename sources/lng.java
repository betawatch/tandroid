// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lng extends nng {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ nng r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lng(nng nngVar, int i, int i2) {
        super((byte) 0);
        this.r = nngVar;
        this.h = i;
        this.n = i2;
    }

    @Override // kmg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pmi.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // kmg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // kmg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // nng, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final nng subList(int i, int i2) {
        pmi.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
