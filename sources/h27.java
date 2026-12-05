// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class h27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y27 b;

    public /* synthetic */ h27(y27 y27Var, byte b) {
        this.a = b;
        this.b = y27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                y27Var.m0(new h27(y27Var, (byte) 1));
                break;
            default:
                y27Var.p0();
                break;
        }
    }
}
