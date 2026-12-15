// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ io6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fl6(io6 io6Var, int i, boolean z, boolean z2) {
        this.b = io6Var;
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
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.N1(z3, z2, z);
                break;
            default:
                boolean z4 = io6Var.K;
                io6Var.K = z3;
                io6Var.N1(z2, z, true);
                io6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ fl6(io6 io6Var, boolean z, boolean z2, boolean z3) {
        this.b = io6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
