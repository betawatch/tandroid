// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class loi {
    public static final loi c;
    public static final loi d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (toi.d) {
            d = null;
            c = null;
        } else {
            d = new loi(false, null);
            c = new loi(true, null);
        }
    }

    public loi(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
