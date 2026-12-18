// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class the extends nhe {
    public static final the e = new the(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public the(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // nhe, ahe
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // ahe
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bsf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // ahe
    public final boolean k() {
        return false;
    }

    @Override // ahe
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
