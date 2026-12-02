// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ttd {
    public static final ttd c;
    public static final ttd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (lud.f) {
            d = null;
            c = null;
        } else {
            d = new ttd(false, null);
            c = new ttd(true, null);
        }
    }

    public ttd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
