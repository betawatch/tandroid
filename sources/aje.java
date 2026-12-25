// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aje extends uie {
    public static final aje e = new aje(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public aje(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // uie, hie
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // hie
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gtf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // hie
    public final boolean k() {
        return false;
    }

    @Override // hie
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
