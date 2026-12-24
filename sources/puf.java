// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
