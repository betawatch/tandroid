// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp0 b;
    public final /* synthetic */ x89 c;

    public /* synthetic */ h99(hp0 hp0Var, x89 x89Var, byte b) {
        this.a = b;
        this.b = hp0Var;
        this.c = x89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x89 x89Var = this.c;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new h99(hp0Var, x89Var, (byte) 1));
                break;
            default:
                hp0Var.removeView(x89Var);
                break;
        }
    }
}
