// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c5e extends j5e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ j5e e;

    public c5e(j5e j5eVar, int i, int i2) {
        this.e = j5eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mff.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // w4e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // w4e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // w4e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // j5e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final j5e subList(int i, int i2) {
        mff.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
