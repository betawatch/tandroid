// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class std {
    public static final std c;
    public static final std d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (kud.f) {
            d = null;
            c = null;
        } else {
            d = new std(false, null);
            c = new std(true, null);
        }
    }

    public std(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
