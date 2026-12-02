// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gff extends ohf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ ohf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gff(ohf ohfVar, int i, int i2) {
        super((byte) 2);
        this.r = ohfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ecf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // jjd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // jjd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // jjd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // ohf, java.util.List
    /* renamed from: l */
    public final ohf subList(int i, int i2) {
        ecf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
