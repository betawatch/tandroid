// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vu6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pr6(vu6 vu6Var, int i, boolean z, boolean z2) {
        this.b = vu6Var;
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
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                vu6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = vu6Var.N;
                vu6Var.N = z3;
                vu6Var.c2(z2, z, true);
                vu6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ pr6(vu6 vu6Var, boolean z, boolean z2, boolean z3) {
        this.b = vu6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
