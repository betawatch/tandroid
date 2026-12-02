// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cp5 {
    public static final qo8 c = new qo8("|S||P|");
    public static final qo8 d = new qo8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final cy5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cp5(ik4 ik4Var) {
        ik4Var.a();
        this.a = new cy5(ik4Var.a, "com.google.android.gms.appid");
        ik4Var.a();
        xk4 xk4Var = ik4Var.c;
        String str = xk4Var.e;
        if (str == null) {
            ik4Var.a();
            str = xk4Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] split = str.split(":");
                if (split.length == 4) {
                    str = split[1];
                }
                str = null;
            }
        }
        this.b = str;
    }
}
