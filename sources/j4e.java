// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j4e extends q4e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ q4e e;

    public j4e(q4e q4eVar, int i, int i2) {
        this.e = q4eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        sef.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // d4e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // d4e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // d4e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // q4e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final q4e subList(int i, int i2) {
        sef.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
