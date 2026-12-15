// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i2 {
    public static final i2 c;
    public static final i2 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (u2.d) {
            d = null;
            c = null;
        } else {
            d = new i2(false, null);
            c = new i2(true, null);
        }
    }

    public i2(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
