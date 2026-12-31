// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lp5 {
    public static final hp8 c = new hp8("|S||P|");
    public static final hp8 d = new hp8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final ty5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lp5(rk4 rk4Var) {
        rk4Var.a();
        this.a = new ty5(rk4Var.a, "com.google.android.gms.appid");
        rk4Var.a();
        gl4 gl4Var = rk4Var.c;
        String str = gl4Var.e;
        if (str == null) {
            rk4Var.a();
            str = gl4Var.b;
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
