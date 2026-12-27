// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fy5 {
    public static final x09 c = new x09("|S||P|");
    public static final x09 d = new x09("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final v76 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fy5(yq4 yq4Var) {
        yq4Var.a();
        this.a = new v76(yq4Var.a, "com.google.android.gms.appid");
        yq4Var.a();
        nr4 nr4Var = yq4Var.c;
        String str = nr4Var.e;
        if (str == null) {
            yq4Var.a();
            str = nr4Var.b;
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
