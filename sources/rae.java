// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rae {
    public static final rae c;
    public static final rae d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (jbe.f) {
            d = null;
            c = null;
        } else {
            d = new rae(false, null);
            c = new rae(true, null);
        }
    }

    public rae(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
