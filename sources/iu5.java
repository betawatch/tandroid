// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iu5 implements c29, o7a {
    public final Object a;

    public /* synthetic */ iu5(Object obj) {
        this.a = obj;
    }

    public static iu5 a(Object obj) {
        if (obj != null) {
            return new iu5(obj);
        }
        g7d.j("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (upd.b == null) {
            upd.b = new s40();
        }
        synchronized (upd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // d29
    public final Object get() {
        return this.a;
    }
}
