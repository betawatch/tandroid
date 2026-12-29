// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ss5 {
    public static final eu8 c = new eu8("|S||P|");
    public static final eu8 d = new eu8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final e26 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ss5(en4 en4Var) {
        en4Var.a();
        this.a = new e26(en4Var.a, "com.google.android.gms.appid");
        en4Var.a();
        tn4 tn4Var = en4Var.c;
        String str = tn4Var.e;
        if (str == null) {
            en4Var.a();
            str = tn4Var.b;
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
