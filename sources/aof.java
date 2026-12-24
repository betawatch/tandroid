// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class aof extends iqf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ iqf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aof(iqf iqfVar, int i, int i2) {
        super((byte) 2);
        this.r = iqfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        alf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // dsd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // dsd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // dsd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // iqf, java.util.List
    /* renamed from: l */
    public final iqf subList(int i, int i2) {
        alf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
