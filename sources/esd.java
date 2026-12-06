// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class esd extends jsd {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ jsd e;

    public esd(jsd jsdVar, int i, int i2) {
        this.e = jsdVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pdf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // srd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // srd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // srd
    public final boolean l() {
        return true;
    }

    @Override // srd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // jsd, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final jsd subList(int i, int i2) {
        pdf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
