// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ jc6 d;

    public /* synthetic */ ko6(uo6 uo6Var, String str, jc6 jc6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
        this.c = str;
        this.d = jc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        jc6 jc6Var = this.d;
        String str = this.c;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ko6(uo6Var, str, jc6Var, b2));
                break;
            default:
                cq7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                jc6Var.run();
                uo6Var.Q = false;
                break;
        }
    }
}
