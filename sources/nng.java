// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nng extends elg {
    public static final nng e = new nng(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public nng(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // elg, mkg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // mkg
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l7i.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // mkg
    public final int h() {
        return 0;
    }

    @Override // mkg
    public final boolean l() {
        return false;
    }

    @Override // mkg
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
