// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ns5 {
    public static final us8 c = new us8("|S||P|");
    public static final us8 d = new us8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final o16 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ns5(jm4 jm4Var) {
        jm4Var.a();
        this.a = new o16(jm4Var.a, "com.google.android.gms.appid");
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
