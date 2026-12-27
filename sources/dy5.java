// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dy5 {
    public static final xz8 c = new xz8("|S||P|");
    public static final xz8 d = new xz8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final t76 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dy5(xq4 xq4Var) {
        xq4Var.a();
        this.a = new t76(xq4Var.a, "com.google.android.gms.appid");
        xq4Var.a();
        mr4 mr4Var = xq4Var.c;
        String str = mr4Var.e;
        if (str == null) {
            xq4Var.a();
            str = mr4Var.b;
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
