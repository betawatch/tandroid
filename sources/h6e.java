// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h6e extends m6e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ m6e e;

    public h6e(m6e m6eVar, int i, int i2) {
        this.e = m6eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // v5e
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hsf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // v5e
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // v5e
    public final boolean l() {
        return true;
    }

    @Override // v5e
    public final Object[] m() {
        return this.e.m();
    }

    @Override // m6e, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final m6e subList(int i, int i2) {
        hsf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
