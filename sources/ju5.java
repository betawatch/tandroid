// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
