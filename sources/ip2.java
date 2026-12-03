// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                op2Var.presentFragment(cw1.ga(j));
                break;
        }
    }
}
