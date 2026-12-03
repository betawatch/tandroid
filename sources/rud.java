// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rud {
    public static final rud c;
    public static final rud d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (jvd.f) {
            d = null;
            c = null;
        } else {
            d = new rud(false, null);
            c = new rud(true, null);
        }
    }

    public rud(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
