// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ lo6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ il6(lo6 lo6Var, int i, boolean z, boolean z2) {
        this.b = lo6Var;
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
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.N1(z3, z2, z);
                break;
            default:
                boolean z4 = lo6Var.K;
                lo6Var.K = z3;
                lo6Var.N1(z2, z, true);
                lo6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ il6(lo6 lo6Var, boolean z, boolean z2, boolean z3) {
        this.b = lo6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
