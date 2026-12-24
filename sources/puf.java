// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class puf {
    public static final puf c;
    public static final puf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (xuf.d) {
            d = null;
            c = null;
        } else {
            d = new puf(false, null);
            c = new puf(true, null);
        }
    }

    public puf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
