// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ttd {
    public static final ttd c;
    public static final ttd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (lud.f) {
            d = null;
            c = null;
        } else {
            d = new ttd(false, null);
            c = new ttd(true, null);
        }
    }

    public ttd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
