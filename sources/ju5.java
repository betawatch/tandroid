// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ju5 implements d29, p7a {
    public final Object a;

    public /* synthetic */ ju5(Object obj) {
        this.a = obj;
    }

    public static ju5 a(Object obj) {
        if (obj != null) {
            return new ju5(obj);
        }
        h7d.j("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (vpd.b == null) {
            vpd.b = new s40();
        }
        synchronized (vpd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // e29
    public final Object get() {
        return this.a;
    }
}
