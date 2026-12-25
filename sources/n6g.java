// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n6g extends jyf {
    public static final n6g r = new n6g(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public n6g(int i, Object[] objArr) {
        super((byte) 2);
        this.h = objArr;
        this.n = i;
    }

    @Override // jyf, i0e
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // i0e
    public final int g() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qtf.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // i0e
    public final int h() {
        return 0;
    }

    @Override // i0e
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
