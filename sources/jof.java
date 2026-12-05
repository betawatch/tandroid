// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jof {
    public static final jof c;
    public static final jof d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (rof.d) {
            d = null;
            c = null;
        } else {
            d = new jof(false, null);
            c = new jof(true, null);
        }
    }

    public jof(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
