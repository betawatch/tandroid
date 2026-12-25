// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ky5 {
    public static final b09 c = new b09("|S||P|");
    public static final b09 d = new b09("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final a86 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ky5(fr4 fr4Var) {
        fr4Var.a();
        this.a = new a86(fr4Var.a, "com.google.android.gms.appid");
        fr4Var.a();
        ur4 ur4Var = fr4Var.c;
        String str = ur4Var.e;
        if (str == null) {
            fr4Var.a();
            str = ur4Var.b;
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
