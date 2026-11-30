// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vi6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sf6(vi6 vi6Var, int i, boolean z, boolean z2) {
        this.b = vi6Var;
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
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.K1(z3, z2, z);
                break;
            default:
                boolean z4 = vi6Var.K;
                vi6Var.K = z3;
                vi6Var.K1(z2, z, true);
                vi6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ sf6(vi6 vi6Var, boolean z, boolean z2, boolean z3) {
        this.b = vi6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
