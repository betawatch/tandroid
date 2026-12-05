// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;

    public /* synthetic */ i28(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                y28 y28Var = fibVar.i2;
                if (y28Var != null) {
                    y28Var.D0();
                    break;
                }
                break;
            default:
                fibVar.y2.q1.setVisibility(8);
                break;
        }
    }
}
