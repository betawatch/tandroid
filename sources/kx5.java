// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kx5 implements v79 {
    public final Object a;

    public /* synthetic */ kx5(Object obj) {
        this.a = obj;
    }

    public static kx5 a(Object obj) {
        if (obj != null) {
            return new kx5(obj);
        }
        hed.e("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (nxd.b == null) {
            nxd.b = new e50();
        }
        synchronized (nxd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // w79
    public final Object get() {
        return this.a;
    }
}
