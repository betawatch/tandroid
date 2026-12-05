// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hwd {
    public static final hwd c;
    public static final hwd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (zwd.f) {
            d = null;
            c = null;
        } else {
            d = new hwd(false, null);
            c = new hwd(true, null);
        }
    }

    public hwd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
