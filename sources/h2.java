// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h2 {
    public static final h2 c;
    public static final h2 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (t2.d) {
            d = null;
            c = null;
        } else {
            d = new h2(false, null);
            c = new h2(true, null);
        }
    }

    public h2(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
