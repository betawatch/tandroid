// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dp5 {
    public static final po8 c = new po8("|S||P|");
    public static final po8 d = new po8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final dy5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dp5(ik4 ik4Var) {
        ik4Var.a();
        this.a = new dy5(ik4Var.a, "com.google.android.gms.appid");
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
