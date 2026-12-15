// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ps5 {
    public static final ws8 c = new ws8("|S||P|");
    public static final ws8 d = new ws8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final q16 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ps5(jm4 jm4Var) {
        jm4Var.a();
        this.a = new q16(jm4Var.a, "com.google.android.gms.appid");
        jm4Var.a();
        ym4 ym4Var = jm4Var.c;
        String str = ym4Var.e;
        if (str == null) {
            jm4Var.a();
            str = ym4Var.b;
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
