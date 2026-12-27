// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tq9 extends t06 {
    public static final tq9 e = new tq9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public tq9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // t06, o06
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i4h.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // o06
    public final Object[] h() {
        return this.c;
    }

    @Override // o06
    public final int k() {
        return this.d;
    }

    @Override // o06
    public final int l() {
        return 0;
    }

    @Override // o06
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
