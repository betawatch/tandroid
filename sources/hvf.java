// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hvf {
    public static final hvf c;
    public static final hvf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (zvf.f) {
            d = null;
            c = null;
        } else {
            d = new hvf(false, null);
            c = new hvf(true, null);
        }
    }

    public hvf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
