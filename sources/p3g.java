// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p3g extends j3g {
    public static final p3g e = new p3g(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public p3g(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // j3g, w2g
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // w2g
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zdh.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // w2g
    public final boolean k() {
        return false;
    }

    @Override // w2g
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
