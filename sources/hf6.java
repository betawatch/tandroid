// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y26 d;

    public /* synthetic */ hf6(rf6 rf6Var, String str, y26 y26Var, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = str;
        this.d = y26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        y26 y26Var = this.d;
        String str = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new hf6(rf6Var, str, y26Var, b2));
                break;
            default:
                gg7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                y26Var.run();
                rf6Var.Q = false;
                break;
        }
    }
}
