// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class psi extends mki {
    public static final psi r = new psi(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public psi(int i, Object[] objArr) {
        super((byte) 2);
        this.h = objArr;
        this.n = i;
    }

    @Override // mki, pmg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // pmg
    public final int g() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xji.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // pmg
    public final int h() {
        return 0;
    }

    @Override // pmg
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
