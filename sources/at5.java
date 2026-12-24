// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class at5 {
    public static final mu8 c = new mu8("|S||P|");
    public static final mu8 d = new mu8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final b26 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public at5(dm4 dm4Var) {
        dm4Var.a();
        this.a = new b26(dm4Var.a, "com.google.android.gms.appid");
        dm4Var.a();
        sm4 sm4Var = dm4Var.c;
        String str = sm4Var.e;
        if (str == null) {
            dm4Var.a();
            str = sm4Var.b;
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
