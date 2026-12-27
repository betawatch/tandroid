// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ltf extends crf {
    public static final ltf e = new ltf(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public ltf(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // crf, lqf
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // lqf
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bdh.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // lqf
    public final int h() {
        return 0;
    }

    @Override // lqf
    public final boolean l() {
        return false;
    }

    @Override // lqf
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
