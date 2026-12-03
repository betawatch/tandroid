// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class epd extends lld {
    public static final epd r = new epd(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public epd(int i, Object[] objArr) {
        super((byte) 0);
        this.h = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zdf.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // lld, ikd
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // ikd
    public final int i() {
        return this.n;
    }

    @Override // ikd
    public final int j() {
        return 0;
    }

    @Override // ikd
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
