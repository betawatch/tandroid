// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rud {
    public static final rud c;
    public static final rud d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (jvd.f) {
            d = null;
            c = null;
        } else {
            d = new rud(false, null);
            c = new rud(true, null);
        }
    }

    public rud(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
