// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s5g extends r5g {
    public static final s5g s = new s5g(new Object[0]);
    public final transient Object[] r;

    public s5g(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override // r5g, o5g
    public final int c(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p6i.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // o5g
    public final Object[] k() {
        return this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
