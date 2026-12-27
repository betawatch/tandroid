// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class obf extends nbf {
    public static final obf s = new obf(new Object[0]);
    public final transient Object[] r;

    public obf(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override // nbf, kbf
    public final int c(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ech.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // kbf
    public final Object[] k() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
