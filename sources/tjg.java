// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tjg extends khg {
    public static final tjg e = new tjg(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public tjg(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // khg, sgg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // sgg
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t3i.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // sgg
    public final int h() {
        return 0;
    }

    @Override // sgg
    public final boolean l() {
        return false;
    }

    @Override // sgg
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
