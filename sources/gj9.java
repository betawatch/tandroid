// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gj9 extends fv5 {
    public static final gj9 e = new gj9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public gj9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // fv5, av5
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wyh.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // av5
    public final Object[] h() {
        return this.c;
    }

    @Override // av5
    public final int k() {
        return this.d;
    }

    @Override // av5
    public final int l() {
        return 0;
    }

    @Override // av5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
