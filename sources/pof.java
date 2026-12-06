// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pof {
    public static final pof c;
    public static final pof d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (xof.d) {
            d = null;
            c = null;
        } else {
            d = new pof(false, null);
            c = new pof(true, null);
        }
    }

    public pof(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
