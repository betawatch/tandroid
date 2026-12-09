// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tif extends blf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ blf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tif(blf blfVar, int i, int i2) {
        super((byte) 2);
        this.r = blfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uff.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // wmd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // wmd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // wmd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // blf, java.util.List
    /* renamed from: l */
    public final blf subList(int i, int i2) {
        uff.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
