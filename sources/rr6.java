// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xu6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rr6(xu6 xu6Var, int i, boolean z, boolean z2) {
        this.b = xu6Var;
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
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = xu6Var.N;
                xu6Var.N = z3;
                xu6Var.c2(z2, z, true);
                xu6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ rr6(xu6 xu6Var, boolean z, boolean z2, boolean z3) {
        this.b = xu6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
