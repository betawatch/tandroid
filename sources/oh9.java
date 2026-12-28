// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oh9 extends dv5 {
    public static final oh9 e = new oh9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public oh9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // dv5, yu5
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        evh.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // yu5
    public final Object[] h() {
        return this.c;
    }

    @Override // yu5
    public final int k() {
        return this.d;
    }

    @Override // yu5
    public final int l() {
        return 0;
    }

    @Override // yu5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
