// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qri extends osi {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ osi r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qri(osi osiVar, int i, int i2) {
        super((byte) 3);
        this.r = osiVar;
        this.h = i;
        this.n = i2;
    }

    @Override // pmg
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nli.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // pmg
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override // pmg
    public final Object[] k() {
        return this.r.k();
    }

    @Override // osi, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final osi subList(int i, int i2) {
        nli.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
