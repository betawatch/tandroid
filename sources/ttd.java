// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
