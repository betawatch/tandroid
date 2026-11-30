// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cn5 {
    public static final bm8 c = new bm8("|S||P|");
    public static final bm8 d = new bm8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final bw5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cn5(gj4 gj4Var) {
        gj4Var.a();
        this.a = new bw5(gj4Var.a, "com.google.android.gms.appid");
        gj4Var.a();
        vj4 vj4Var = gj4Var.c;
        String str = vj4Var.e;
        if (str == null) {
            gj4Var.a();
            str = vj4Var.b;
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
