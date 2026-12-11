// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pr5 {
    public static final qr8 c = new qr8("|S||P|");
    public static final qr8 d = new qr8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final p06 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pr5(sl4 sl4Var) {
        sl4Var.a();
        this.a = new p06(sl4Var.a, "com.google.android.gms.appid");
        sl4Var.a();
        hm4 hm4Var = sl4Var.c;
        String str = hm4Var.e;
        if (str == null) {
            sl4Var.a();
            str = hm4Var.b;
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
