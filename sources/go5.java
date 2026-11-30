// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class go5 {
    public static final kn8 c = new kn8("|S||P|");
    public static final kn8 d = new kn8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final ex5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public go5(mj4 mj4Var) {
        mj4Var.a();
        this.a = new ex5(mj4Var.a, "com.google.android.gms.appid");
        mj4Var.a();
        bk4 bk4Var = mj4Var.c;
        String str = bk4Var.e;
        if (str == null) {
            mj4Var.a();
            str = bk4Var.b;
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
