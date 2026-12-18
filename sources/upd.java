// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class upd extends tpd {
    public static final upd s = new upd(new Object[0]);
    public final transient Object[] r;

    public upd(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override // tpd, qpd
    public final int f(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tpf.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // qpd
    public final Object[] k() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
