// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class on4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn4 b;
    public final /* synthetic */ pw9 c;

    public /* synthetic */ on4(tn4 tn4Var, pw9 pw9Var, byte b) {
        this.a = b;
        this.b = tn4Var;
        this.c = pw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.c;
        tn4 tn4Var = this.b;
        tn4Var.getClass();
        switch (b) {
            case 0:
                pl.f3(new on4(tn4Var, pw9Var, (byte) 1), 320L);
                break;
            default:
                pw9Var.a(new wl3(tn4Var, (byte) 9));
                break;
        }
    }
}
