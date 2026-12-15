// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ezd {
    public static final ezd c;
    public static final ezd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (wzd.f) {
            d = null;
            c = null;
        } else {
            d = new ezd(false, null);
            c = new ezd(true, null);
        }
    }

    public ezd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
