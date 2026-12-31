// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class soi {
    public static final soi c;
    public static final soi d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (api.d) {
            d = null;
            c = null;
        } else {
            d = new soi(false, null);
            c = new soi(true, null);
        }
    }

    public soi(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
