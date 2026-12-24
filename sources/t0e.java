// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t0e extends jyd {
    public static final t0e e = new t0e(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public t0e(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // jyd, sxd
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pjf.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // sxd
    public final int i() {
        return this.d;
    }

    @Override // sxd
    public final int j() {
        return 0;
    }

    @Override // sxd
    public final boolean l() {
        return false;
    }

    @Override // sxd
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
