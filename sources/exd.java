// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class exd extends wud {
    public static final exd e = new exd(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public exd(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        egf.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // wud, fud
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // fud
    public final int i() {
        return this.d;
    }

    @Override // fud
    public final int j() {
        return 0;
    }

    @Override // fud
    public final boolean l() {
        return false;
    }

    @Override // fud
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
