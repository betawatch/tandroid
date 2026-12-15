// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class drf {
    public static final drf c;
    public static final drf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (lrf.d) {
            d = null;
            c = null;
        } else {
            d = new drf(false, null);
            c = new drf(true, null);
        }
    }

    public drf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
