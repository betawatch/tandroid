// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ z56 d;

    public /* synthetic */ ai6(ki6 ki6Var, String str, z56 z56Var, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = str;
        this.d = z56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        z56 z56Var = this.d;
        String str = this.c;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ai6(ki6Var, str, z56Var, b2));
                break;
            default:
                oj7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                z56Var.run();
                ki6Var.Q = false;
                break;
        }
    }
}
