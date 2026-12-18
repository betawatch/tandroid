// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pq6(ut6 ut6Var, int i, boolean z, boolean z2) {
        this.b = ut6Var;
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
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.U1(z3, z2, z);
                break;
            default:
                boolean z4 = ut6Var.N;
                ut6Var.N = z3;
                ut6Var.U1(z2, z, true);
                ut6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ pq6(ut6 ut6Var, boolean z, boolean z2, boolean z3) {
        this.b = ut6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
