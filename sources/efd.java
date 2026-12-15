// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class efd extends dfd {
    public static final efd s = new efd(new Object[0]);
    public final transient Object[] r;

    public efd(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uef.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // dfd, afd
    public final int h(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override // afd
    public final Object[] k() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
