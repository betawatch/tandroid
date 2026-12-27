// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class up9 extends r06 {
    public static final up9 e = new up9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public up9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // r06, m06
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v2h.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // m06
    public final Object[] h() {
        return this.c;
    }

    @Override // m06
    public final int k() {
        return this.d;
    }

    @Override // m06
    public final int l() {
        return 0;
    }

    @Override // m06
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
