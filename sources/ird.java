// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ird {
    public static final ird c;
    public static final ird d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (asd.f) {
            d = null;
            c = null;
        } else {
            d = new ird(false, null);
            c = new ird(true, null);
        }
    }

    public ird(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
