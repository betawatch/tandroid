// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ko6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hl6(ko6 ko6Var, int i, boolean z, boolean z2) {
        this.b = ko6Var;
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
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.N1(z3, z2, z);
                break;
            default:
                boolean z4 = ko6Var.K;
                ko6Var.K = z3;
                ko6Var.N1(z2, z, true);
                ko6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ hl6(ko6 ko6Var, boolean z, boolean z2, boolean z3) {
        this.b = ko6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
