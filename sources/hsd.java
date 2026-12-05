// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hsd extends opd {
    public static final hsd r = new hsd(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public hsd(int i, Object[] objArr) {
        super((byte) 1);
        this.h = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        iif.b(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // opd, yld
    public final int h(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // yld
    public final int i() {
        return this.n;
    }

    @Override // yld
    public final int j() {
        return 0;
    }

    @Override // yld
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
