// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class msd extends tpd {
    public static final msd r = new msd(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public msd(int i, Object[] objArr) {
        super((byte) 1);
        this.h = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oif.b(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // tpd, dmd
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // dmd
    public final int i() {
        return this.n;
    }

    @Override // dmd
    public final int j() {
        return 0;
    }

    @Override // dmd
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
