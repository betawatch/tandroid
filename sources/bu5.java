// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du5 b;
    public final /* synthetic */ s78 c;

    public /* synthetic */ bu5(du5 du5Var, s78 s78Var, byte b) {
        this.a = b;
        this.b = du5Var;
        this.c = s78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s78 s78Var = this.c;
        du5 du5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new bu5(du5Var, s78Var, (byte) 1));
                break;
            default:
                du5Var.i = s78Var.a;
                break;
        }
    }
}
