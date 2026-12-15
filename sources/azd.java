// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class azd {
    public static final azd c;
    public static final azd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (szd.f) {
            d = null;
            c = null;
        } else {
            d = new azd(false, null);
            c = new azd(true, null);
        }
    }

    public azd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
