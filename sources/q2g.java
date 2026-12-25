// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q2g {
    public static final q2g c;
    public static final q2g d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (y2g.d) {
            d = null;
            c = null;
        } else {
            d = new q2g(false, null);
            c = new q2g(true, null);
        }
    }

    public q2g(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
