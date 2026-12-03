// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fpd extends mld {
    public static final fpd r = new fpd(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public fpd(int i, Object[] objArr) {
        super((byte) 0);
        this.h = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        aef.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // mld, jkd
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // jkd
    public final int i() {
        return this.n;
    }

    @Override // jkd
    public final int j() {
        return 0;
    }

    @Override // jkd
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
