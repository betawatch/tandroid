// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class umf {
    public static final umf c;
    public static final umf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (cnf.d) {
            d = null;
            c = null;
        } else {
            d = new umf(false, null);
            c = new umf(true, null);
        }
    }

    public umf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
