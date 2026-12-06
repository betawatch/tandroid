// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mwd {
    public static final mwd c;
    public static final mwd d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (exd.f) {
            d = null;
            c = null;
        } else {
            d = new mwd(false, null);
            c = new mwd(true, null);
        }
    }

    public mwd(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
