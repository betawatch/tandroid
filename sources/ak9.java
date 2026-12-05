// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk9 b;

    public /* synthetic */ ak9(dk9 dk9Var, byte b) {
        this.a = b;
        this.b = dk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                dk9Var.T0();
                break;
            default:
                dk9Var.Z1.O(true);
                pl.f3(new ak9(dk9Var, (byte) 0), 150L);
                break;
        }
    }
}
