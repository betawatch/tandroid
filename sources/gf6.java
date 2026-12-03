// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ h36 d;

    public /* synthetic */ gf6(qf6 qf6Var, String str, h36 h36Var, byte b) {
        this.a = b;
        this.b = qf6Var;
        this.c = str;
        this.d = h36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        h36 h36Var = this.d;
        String str = this.c;
        qf6 qf6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new gf6(qf6Var, str, h36Var, b2));
                break;
            default:
                ah7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                h36Var.run();
                qf6Var.Q = false;
                break;
        }
    }
}
