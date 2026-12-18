// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p7e extends g5e {
    public static final p7e e = new p7e(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public p7e(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // g5e, p4e
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p4e
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        brf.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p4e
    public final int j() {
        return 0;
    }

    @Override // p4e
    public final boolean l() {
        return false;
    }

    @Override // p4e
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
