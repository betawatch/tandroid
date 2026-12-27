// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a2g extends u1g {
    public static final a2g e = new a2g(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public a2g(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // u1g, h1g
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // h1g
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        lch.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // h1g
    public final boolean k() {
        return false;
    }

    @Override // h1g
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
