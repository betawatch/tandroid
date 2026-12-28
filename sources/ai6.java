// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g66 d;

    public /* synthetic */ ai6(ki6 ki6Var, String str, g66 g66Var, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
        this.d = g66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        g66 g66Var = this.d;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ai6(ki6Var, str, g66Var, b2));
                break;
            default:
                gj7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                g66Var.run();
                ki6Var.Q = false;
                break;
        }
    }
}
