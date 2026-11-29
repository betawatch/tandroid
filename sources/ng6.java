// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rj6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ng6(rj6 rj6Var, int i, boolean z, boolean z2) {
        this.b = rj6Var;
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
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = rj6Var.K;
                rj6Var.K = z3;
                rj6Var.L1(z2, z, true);
                rj6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ ng6(rj6 rj6Var, boolean z, boolean z2, boolean z3) {
        this.b = rj6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
