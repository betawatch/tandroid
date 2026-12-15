// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hrf {
    public static final hrf c;
    public static final hrf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (prf.d) {
            d = null;
            c = null;
        } else {
            d = new hrf(false, null);
            c = new hrf(true, null);
        }
    }

    public hrf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
