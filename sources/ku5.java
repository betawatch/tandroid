// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ku5 implements d29, p7a {
    public final Object a;

    public /* synthetic */ ku5(Object obj) {
        this.a = obj;
    }

    public static ku5 a(Object obj) {
        if (obj != null) {
            return new ku5(obj);
        }
        h7d.j("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (upd.b == null) {
            upd.b = new t40();
        }
        synchronized (upd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // e29
    public final Object get() {
        return this.a;
    }
}
