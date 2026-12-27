// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qpf extends wmf {
    public static final qpf r = new qpf(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public qpf(int i, Object[] objArr) {
        super((byte) 1);
        this.h = objArr;
        this.n = i;
    }

    @Override // wmf, jjf
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // jjf
    public final int g() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ahh.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // jjf
    public final int h() {
        return 0;
    }

    @Override // jjf
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
