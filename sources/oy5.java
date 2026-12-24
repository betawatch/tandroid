// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oy5 {
    public static final a19 c = new a19("|S||P|");
    public static final a19 d = new a19("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final d86 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oy5(hr4 hr4Var) {
        hr4Var.a();
        this.a = new d86(hr4Var.a, "com.google.android.gms.appid");
        hr4Var.a();
        wr4 wr4Var = hr4Var.c;
        String str = wr4Var.e;
        if (str == null) {
            hr4Var.a();
            str = wr4Var.b;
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
