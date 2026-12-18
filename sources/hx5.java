// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hx5 {
    public static final nz8 c = new nz8("|S||P|");
    public static final nz8 d = new nz8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final v66 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hx5(aq4 aq4Var) {
        aq4Var.a();
        this.a = new v66(aq4Var.a, "com.google.android.gms.appid");
        aq4Var.a();
        pq4 pq4Var = aq4Var.c;
        String str = pq4Var.e;
        if (str == null) {
            aq4Var.a();
            str = pq4Var.b;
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
