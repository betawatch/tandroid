// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nn6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kk6(nn6 nn6Var, int i, boolean z, boolean z2) {
        this.b = nn6Var;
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
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.M1(z3, z2, z);
                break;
            default:
                boolean z4 = nn6Var.K;
                nn6Var.K = z3;
                nn6Var.M1(z2, z, true);
                nn6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ kk6(nn6 nn6Var, boolean z, boolean z2, boolean z3) {
        this.b = nn6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
