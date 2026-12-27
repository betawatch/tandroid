// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class stf {
    public static final stf c;
    public static final stf d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (kuf.f) {
            d = null;
            c = null;
        } else {
            d = new stf(false, null);
            c = new stf(true, null);
        }
    }

    public stf(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
