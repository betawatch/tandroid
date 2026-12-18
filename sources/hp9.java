// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hp9 extends uz5 {
    public static final hp9 e = new hp9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public hp9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // uz5, pz5
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nif.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // pz5
    public final Object[] j() {
        return this.c;
    }

    @Override // pz5
    public final int k() {
        return this.d;
    }

    @Override // pz5
    public final int l() {
        return 0;
    }

    @Override // pz5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
