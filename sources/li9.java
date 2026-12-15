// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class li9 extends bv5 {
    public static final li9 e = new li9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public li9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o7f.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // bv5, vu5
    public final int i(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // vu5
    public final Object[] j() {
        return this.c;
    }

    @Override // vu5
    public final int k() {
        return this.d;
    }

    @Override // vu5
    public final int l() {
        return 0;
    }

    @Override // vu5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
