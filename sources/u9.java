// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u9 implements t49, u9a {
    public final Object a;

    public /* synthetic */ u9(Object obj) {
        this.a = obj;
    }

    public static u9 a(Object obj) {
        if (obj != null) {
            return new u9(obj);
        }
        t8d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (bsd.b == null) {
            bsd.b = new d50();
        }
        synchronized (bsd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // u49
    public final Object get() {
        return this.a;
    }
}
