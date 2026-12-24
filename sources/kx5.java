// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        hed.f("instance cannot be null");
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
