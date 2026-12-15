// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ji9 extends zu5 {
    public static final ji9 e = new ji9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public ji9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m7f.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // zu5, tu5
    public final int i(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // tu5
    public final Object[] j() {
        return this.c;
    }

    @Override // tu5
    public final int k() {
        return this.d;
    }

    @Override // tu5
    public final int l() {
        return 0;
    }

    @Override // tu5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
