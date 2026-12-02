// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class spf extends ohf {
    public static final spf r = new spf(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public spf(int i, Object[] objArr) {
        super((byte) 2);
        this.h = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ecf.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // ohf, jjd
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // jjd
    public final int i() {
        return this.n;
    }

    @Override // jjd
    public final int j() {
        return 0;
    }

    @Override // jjd
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
