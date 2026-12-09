// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qr5 {
    public static final as8 c = new as8("|S||P|");
    public static final as8 d = new as8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final r06 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qr5(sl4 sl4Var) {
        sl4Var.a();
        this.a = new r06(sl4Var.a, "com.google.android.gms.appid");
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
