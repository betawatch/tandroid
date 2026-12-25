// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
