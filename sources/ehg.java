// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ehg extends khg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ khg e;

    public ehg(khg khgVar, int i, int i2) {
        this.e = khgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // sgg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t3i.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // sgg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // sgg
    public final boolean l() {
        return true;
    }

    @Override // sgg
    public final Object[] m() {
        return this.e.m();
    }

    @Override // khg, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final khg subList(int i, int i2) {
        t3i.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
