// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ks5 {
    public static final qs8 c = new qs8("|S||P|");
    public static final qs8 d = new qs8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final l16 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ks5(gm4 gm4Var) {
        gm4Var.a();
        this.a = new l16(gm4Var.a, "com.google.android.gms.appid");
        gm4Var.a();
        vm4 vm4Var = gm4Var.c;
        String str = vm4Var.e;
        if (str == null) {
            gm4Var.a();
            str = vm4Var.b;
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
