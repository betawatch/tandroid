// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ndi {
    public static final ndi c;
    public static final ndi d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (vdi.d) {
            d = null;
            c = null;
        } else {
            d = new ndi(false, null);
            c = new ndi(true, null);
        }
    }

    public ndi(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
