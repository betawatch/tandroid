// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ q36 d;

    public /* synthetic */ qf6(ag6 ag6Var, String str, q36 q36Var, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = str;
        this.d = q36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        q36 q36Var = this.d;
        String str = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new qf6(ag6Var, str, q36Var, b2));
                break;
            default:
                kh7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                q36Var.run();
                ag6Var.Q = false;
                break;
        }
    }
}
