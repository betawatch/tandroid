// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nn5 {
    public static final hm8 c = new hm8("|S||P|");
    public static final hm8 d = new hm8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final qw5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nn5(xi4 xi4Var) {
        xi4Var.a();
        this.a = new qw5(xi4Var.a, "com.google.android.gms.appid");
        xi4Var.a();
        mj4 mj4Var = xi4Var.c;
        String str = mj4Var.e;
        if (str == null) {
            xi4Var.a();
            str = mj4Var.b;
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
