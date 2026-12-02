// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xk6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uh6(xk6 xk6Var, int i, boolean z, boolean z2) {
        this.b = xk6Var;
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
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                xk6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = xk6Var.K;
                xk6Var.K = z3;
                xk6Var.L1(z2, z, true);
                xk6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ uh6(xk6 xk6Var, boolean z, boolean z2, boolean z3) {
        this.b = xk6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
