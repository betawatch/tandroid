// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro0 b;

    public /* synthetic */ co0(ro0 ro0Var, byte b) {
        this.a = b;
        this.b = ro0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ro0 ro0Var = this.b;
        switch (b) {
            case 0:
                ro0Var.a(null);
                break;
            default:
                pl.e3(new co0(ro0Var, (byte) 0));
                break;
        }
    }
}
