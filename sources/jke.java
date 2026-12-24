// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jke extends dke {
    public static final jke e = new jke(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public jke(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // dke, qje
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // qje
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ouf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // qje
    public final boolean k() {
        return false;
    }

    @Override // qje
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
