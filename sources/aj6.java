// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ dm6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aj6(dm6 dm6Var, int i, boolean z, boolean z2) {
        this.b = dm6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                dm6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = dm6Var.K;
                dm6Var.K = z3;
                dm6Var.L1(z2, z, true);
                dm6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ aj6(dm6 dm6Var, boolean z, boolean z2, boolean z3) {
        this.b = dm6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
