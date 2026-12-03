// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
