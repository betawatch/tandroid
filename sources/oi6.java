// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rl6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oi6(rl6 rl6Var, int i, boolean z, boolean z2) {
        this.b = rl6Var;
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
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = rl6Var.K;
                rl6Var.K = z3;
                rl6Var.L1(z2, z, true);
                rl6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ oi6(rl6 rl6Var, boolean z, boolean z2, boolean z3) {
        this.b = rl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
