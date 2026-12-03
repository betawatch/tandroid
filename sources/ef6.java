// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ f36 d;

    public /* synthetic */ ef6(of6 of6Var, String str, f36 f36Var, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = str;
        this.d = f36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        f36 f36Var = this.d;
        String str = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new ef6(of6Var, str, f36Var, b2));
                break;
            default:
                yg7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                f36Var.run();
                of6Var.Q = false;
                break;
        }
    }
}
