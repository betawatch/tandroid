// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qyd {
    public static final qyd c;
    public static final qyd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (izd.f) {
            d = null;
            c = null;
        } else {
            d = new qyd(false, null);
            c = new qyd(true, null);
        }
    }

    public qyd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
