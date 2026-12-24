// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eae extends v7e {
    public static final eae e = new eae(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public eae(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // v7e, e7e
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // e7e
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        otf.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // e7e
    public final int h() {
        return 0;
    }

    @Override // e7e
    public final boolean l() {
        return false;
    }

    @Override // e7e
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
