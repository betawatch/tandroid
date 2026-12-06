// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mq5 {
    public static final vq8 c = new vq8("|S||P|");
    public static final vq8 d = new vq8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final nz5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mq5(ol4 ol4Var) {
        ol4Var.a();
        this.a = new nz5(ol4Var.a, "com.google.android.gms.appid");
        ol4Var.a();
        dm4 dm4Var = ol4Var.c;
        String str = dm4Var.e;
        if (str == null) {
            ol4Var.a();
            str = dm4Var.b;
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
