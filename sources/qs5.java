// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qs5 {
    public static final ms8 c = new ms8("|S||P|");
    public static final ms8 d = new ms8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final d26 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qs5(dn4 dn4Var) {
        dn4Var.a();
        this.a = new d26(dn4Var.a, "com.google.android.gms.appid");
        dn4Var.a();
        sn4 sn4Var = dn4Var.c;
        String str = sn4Var.e;
        if (str == null) {
            dn4Var.a();
            str = sn4Var.b;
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
