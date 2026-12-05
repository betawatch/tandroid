// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fq5 {
    public static final oq8 c = new oq8("|S||P|");
    public static final oq8 d = new oq8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final iz5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fq5(ml4 ml4Var) {
        ml4Var.a();
        this.a = new iz5(ml4Var.a, "com.google.android.gms.appid");
        ml4Var.a();
        bm4 bm4Var = ml4Var.c;
        String str = bm4Var.e;
        if (str == null) {
            ml4Var.a();
            str = bm4Var.b;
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
