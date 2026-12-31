// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h2 {
    public static final h2 c;
    public static final h2 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (u2.f) {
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
