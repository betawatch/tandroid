// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ip2(op2 op2Var, long j, byte b) {
        this.a = b;
        this.b = op2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                op2Var.a0(j);
                break;
            default:
                op2Var.presentFragment(bw1.ga(j));
                break;
        }
    }
}
