// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri4 b;

    public /* synthetic */ sh4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                ri4Var.p0();
                break;
            default:
                ri4Var.o0();
                break;
        }
    }
}
