// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g16 d;

    public /* synthetic */ ed6(nd6 nd6Var, String str, g16 g16Var, byte b) {
        this.a = b;
        this.b = nd6Var;
        this.c = str;
        this.d = g16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        g16 g16Var = this.d;
        String str = this.c;
        nd6 nd6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new ed6(nd6Var, str, g16Var, b2));
                break;
            default:
                ye7.f1().edit().putBoolean("langpack_patched" + str, true).apply();
                g16Var.run();
                nd6Var.Q = false;
                break;
        }
    }
}
