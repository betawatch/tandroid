// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mjf {
    public static final mjf c;
    public static final mjf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (ujf.d) {
            d = null;
            c = null;
        } else {
            d = new mjf(false, null);
            c = new mjf(true, null);
        }
    }

    public mjf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
