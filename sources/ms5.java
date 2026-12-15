// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ms5 {
    public static final ts8 c = new ts8("|S||P|");
    public static final ts8 d = new ts8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final n16 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ms5(im4 im4Var) {
        im4Var.a();
        this.a = new n16(im4Var.a, "com.google.android.gms.appid");
        im4Var.a();
        xm4 xm4Var = im4Var.c;
        String str = xm4Var.e;
        if (str == null) {
            im4Var.a();
            str = xm4Var.b;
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
