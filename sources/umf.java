// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class umf {
    public static final umf c;
    public static final umf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (cnf.d) {
            d = null;
            c = null;
        } else {
            d = new umf(false, null);
            c = new umf(true, null);
        }
    }

    public umf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
