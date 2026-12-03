// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p2e extends w2e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ w2e e;

    public p2e(w2e w2eVar, int i, int i2) {
        this.e = w2eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wcf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // j2e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // j2e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // j2e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // w2e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final w2e subList(int i, int i2) {
        wcf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
